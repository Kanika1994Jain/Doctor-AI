package com.aihealthcare.doctorAssistant.Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;
import com.aihealthcare.doctorAssistant.Entities.Patient;
import com.aihealthcare.doctorAssistant.Entities.PatientResponse;
import com.aihealthcare.doctorAssistant.Entities.Symptom;
import com.aihealthcare.doctorAssistant.Service.FollowUpQuestionService;
import com.aihealthcare.doctorAssistant.Service.PatientResponseService;
import com.aihealthcare.doctorAssistant.Service.PatientService;
import com.aihealthcare.doctorAssistant.Service.SymptomService;
import com.aihealthcare.doctorAssistant.ServiceImpl.GoogleCalendarService;
import com.aihealthcare.doctorAssistant.ServiceImpl.OpenAIService;
import com.aihealthcare.doctorAssistant.ServiceImpl.WhatsAppSender;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private OpenAIService openAIService;

    @Autowired
    private SymptomService symptomService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private FollowUpQuestionService followUpQuestionService;
    
    @Autowired
    private PatientResponseService patientResponseService;
    
    @Autowired
    GoogleCalendarService googleCalendarService;
    
    @Autowired
    private WhatsAppSender whatsAppSender;

    private Map<String, ChatSession> sessionMap = new ConcurrentHashMap<>();

    @PostMapping("/message")
    public ResponseEntity<Map<String, String>> handleMessage(@RequestBody Map<String, String> input) throws IOException {
        String sessionId = input.get("sessionId");
        String userMessage = input.get("message");

        if (sessionId == null || userMessage == null || sessionId.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("response", "Missing sessionId or message."));
        }

        String lowerMsg = userMessage.toLowerCase().trim();

        // If user says "hi" or "hello", start a new session
        if (lowerMsg.equals("hi") || lowerMsg.equals("hello") || lowerMsg.equals("hey")) {
            ChatSession newSession = new ChatSession(); // starts with ASK_NAME_EMAIL
            sessionMap.put(sessionId, newSession);

            return ResponseEntity.ok(Map.of(
                "response", "Hi! Can you please provide your name')?"
            ));
        }
        ChatSession session = sessionMap.computeIfAbsent(sessionId, id -> new ChatSession());

        switch (session.stage) {

            case ASK_NAME:
                // Attempt to extract name and email from one message
                String name = userMessage.trim();//extractName(userMessage);
                //String email = extractEmail(userMessage);

                if (name != null) {
                    session.name = name;
                   // session.email = email;
                    session.stage = Stage.ASK_EMAIL;
                    return ResponseEntity.ok(Map.of("response", "Please provide your email id"));
                } else {
                    // If name not found, ask again or ask plainly
                    return ResponseEntity.ok(Map.of("response", "Please tell me your name."));
                }

            case ASK_EMAIL:
                // Attempt to extract name and email from one message
               // String name = extractName(userMessage);
                String email = userMessage.trim();//extractEmail(userMessage);

                if (email != null) {
                   // session.name = name;
                    session.email = email;
                    session.stage = Stage.ASK_SYMPTOM;
                    return ResponseEntity.ok(Map.of("response", "Thanks " + "! What symptom are you experiencing?"));
                } else {
                    return ResponseEntity.ok(Map.of("response", "That doesn't look like a valid email. Please enter a valid email address."));
                }
                
            case ASK_SYMPTOM:
                Symptom symptom = symptomService.findBySymptom(userMessage.trim());
                if (symptom != null) {
                	session.symptomObj = symptom; // ← Save the full object
                    session.symptom = symptom.getSymptom();
                    session.symptomId = symptom.getSymptomId();
                    session.followUpQuestions = followUpQuestionService.getBySymptom(symptom.getSymptomId());
                    session.stage = Stage.ASK_FOLLOWUPS;
                    session.currentFollowUpIndex = 0;
                    return ResponseEntity.ok(Map.of("response", session.followUpQuestions.get(0).getQuestion()));
                } else {
                    return ResponseEntity.ok(Map.of("response", "Sorry, I couldn't recognize that symptom. Please try again."));
                }

            case ASK_FOLLOWUPS:
                if (session.currentFollowUpIndex < session.followUpQuestions.size()) {
                    session.followUpAnswers.add(userMessage);
                    session.currentFollowUpIndex++;
                }

                if (session.currentFollowUpIndex < session.followUpQuestions.size()) {
                    String nextQuestion = session.followUpQuestions.get(session.currentFollowUpIndex).getQuestion();
                    return ResponseEntity.ok(Map.of("response", nextQuestion));
                } else {
                    session.stage = Stage.COMPLETED;

                    // Save to DB or notify doctor here...
                    Patient patient = new Patient();
                    patient.setName(session.name);
                    patient.setEmail(session.email);
                    patient.setSymptom(session.symptomObj); 
                    patientService.createPatient(patient); // Save patient first to generate ID

                    for (int i = 0; i < session.followUpAnswers.size(); i++) {
                        String answer = session.followUpAnswers.get(i);
                        FollowUpQuestion question = session.followUpQuestions.get(i);

                        PatientResponse patientResponse = new PatientResponse();
                        patientResponse.setPatient(patient);
                        patientResponse.setFollowUpQuestion(question);
                        patientResponse.setAnswer(answer);

                        patientResponseService.createPatientReposnse(patientResponse);
                   // patient.setFollowUpResponses(String.join(" | ", session.followUpAnswers));

                    }
                    try {
                        String description = "Symptom: " + session.symptom + "\nAnswers: " + String.join(", ", session.followUpAnswers);
                        googleCalendarService.createMeeting(session.email, description);
                        
                        // Compose WhatsApp message
                        /*String whatsappMessage = "New Patient Information:\n" +
                                                 "Name: " + session.name + "\n" +
                                                 "Symptom: " + session.symptom + "\n" +
                                                 "Follow-up Responses:\n" + String.join("\n", session.followUpAnswers);
*/
                        StringBuilder whatsappMessage = new StringBuilder();
                        whatsappMessage.append("New Patient Information:\n");
                        whatsappMessage.append("Name: ").append(session.name).append("\n");
                        whatsappMessage.append("Symptom: ").append(session.symptom).append("\n");
                        whatsappMessage.append("Follow-up Responses:\n");

                        // Iterate over follow-up questions and their answers
                        for (int i = 0; i < session.followUpQuestions.size(); i++) {
                            String question = session.followUpQuestions.get(i).getQuestion();
                            String answer = (i < session.followUpAnswers.size()) ? session.followUpAnswers.get(i) : "No answer";
                            whatsappMessage.append(i + 1).append(". ").append(question).append("\n");
                            whatsappMessage.append("   Answer: ").append(answer).append("\n");
                        }
                        // Send WhatsApp message to cardiologist
                        whatsAppSender.sendWhatsAppMessage(whatsappMessage.toString());
                    } catch (Exception e) {
                        e.printStackTrace(); // Or use a logger
                        // Optionally notify user that meeting scheduling failed
                    }
                    return ResponseEntity.ok(Map.of(
                        "response", "Thank you! Your information has been collected. A doctor will contact you shortly."
                    ));
                
                }

            case COMPLETED:
                return ResponseEntity.ok(Map.of("response", "Your information is already collected. A doctor will reach out soon."));

            default:
                return ResponseEntity.ok(Map.of("response", "Something went wrong with your session."));
        }
    }

    // Simple name extraction from sentence
    private String extractName(String message) {
        if (message.toLowerCase().contains("name is")) {
            String[] parts = message.split("name is", 2);
            return parts.length > 1 ? parts[1].split("and")[0].trim() : null;
        }
        return null;
    }

    // Simple email extraction using regex
    private String extractEmail(String message) {
        String regex = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]{2,}";
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(regex).matcher(message);
        return matcher.find() ? matcher.group() : null;
    }

    // ENUM and session class
    private enum Stage {
        ASK_NAME,
        ASK_EMAIL,
        ASK_SYMPTOM,
        ASK_FOLLOWUPS,
        COMPLETED
    }

    private static class ChatSession {
        public Symptom symptomObj;
		Stage stage = Stage.ASK_NAME;
        String name;
        String email;
        String symptom;
        Long symptomId;
        List<FollowUpQuestion> followUpQuestions = new ArrayList<>();
        List<String> followUpAnswers = new ArrayList<>();
        int currentFollowUpIndex = 0;
    }
}
