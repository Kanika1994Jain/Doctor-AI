package com.aihealthcare.doctorAssistant.ServiceImpl;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.CalendarScopes;
import com.google.api.services.calendar.model.ConferenceData;
import com.google.api.services.calendar.model.ConferenceSolutionKey;
import com.google.api.services.calendar.model.CreateConferenceRequest;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventAttendee;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
//import com.google.api.client.json.jackson2.JacksonFactory;


import java.io.FileInputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class GoogleCalendarService {
	
	//private static final String APPLICATION_NAME = "Doctor AI";
    private static final String SERVICE_ACCOUNT_KEY_FILE = "C:/Users/kanika jain/OneDrive/Desktop/kanika/Chhalaang/googleapi_credentials.json";
    private static final String CALENDAR_OWNER_EMAIL = "colourfulkanika1994@gmail.com";//"doctor-ai@doctorai-472006.iam.gserviceaccount.com";  // or doctor's calendar ID/email

    private Calendar getCalendarService() throws Exception {
    	GoogleCredentials credentials;

    	try (FileInputStream serviceAccountStream = new FileInputStream(SERVICE_ACCOUNT_KEY_FILE)) {
    	    
    		credentials = GoogleCredentials.fromStream(serviceAccountStream)
                    .createScoped(Collections.singleton(CalendarScopes.CALENDAR));
                   // .createDelegated(CALENDAR_OWNER_EMAIL);
        }
    	return new Calendar.Builder(
    		    GoogleNetHttpTransport.newTrustedTransport(),
    		    GsonFactory.getDefaultInstance(),
    		    new HttpCredentialsAdapter(credentials))
                .setApplicationName("AI Healthcare Assistant")
                .build();
    }

    public String createMeeting(String patientEmail, String description) throws Exception {
        Calendar service = getCalendarService();

     // Start time = current time + 1 hour
        Date nowPlusOneHour = new Date(System.currentTimeMillis() + 3600 * 1000);
        long startMillis = nowPlusOneHour.getTime();

        // Round to next 15-minute slot
        startMillis += (15 * 60 * 1000) - (startMillis % (15 * 60 * 1000));
        Date meetingStart = new Date(startMillis);
        Date meetingEnd = new Date(startMillis + (15 * 60 * 1000)); // 15 mins

        Event event = new Event()
                .setSummary("Doctor Appointment")
                .setDescription(description)
                .setStart(new EventDateTime()
                        .setDateTime(new DateTime(meetingStart)).setTimeZone(TimeZone.getDefault().getID()))
                .setEnd(new EventDateTime()
                        .setDateTime(new DateTime(meetingEnd))
                        .setTimeZone(TimeZone.getDefault().getID()));

        // Attendees: Patient and Doctor
       /* List<EventAttendee> attendees = Arrays.asList(
                new EventAttendee().setEmail(patientEmail),
                new EventAttendee().setEmail(CALENDAR_OWNER_EMAIL)
        );
        event.setAttendees(attendees);*/

        // Optional: Add Meet link
        ConferenceData conferenceData = new ConferenceData()
                .setCreateRequest(new CreateConferenceRequest()
                        .setRequestId(UUID.randomUUID().toString())
                        .setConferenceSolutionKey(
                                new ConferenceSolutionKey().setType("eventHangout")
                        ));

       // event.setConferenceData(conferenceData);
        //8S4H9MMC46AF2NNDSD3JSJC6
     // Insert event
        event = service.events()
                .insert(CALENDAR_OWNER_EMAIL, event)
                .setConferenceDataVersion(1)
                .execute();

        System.out.printf("Event created: %s\n", event.getHtmlLink());
        return event.getHtmlLink();
    
            }

}
