package com.aihealthcare.doctorAssistant.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;
import com.aihealthcare.doctorAssistant.Entities.Patient;
import com.aihealthcare.doctorAssistant.Entities.PatientResponse;
import com.aihealthcare.doctorAssistant.Repositories.FollowUpQuestionRepository;
import com.aihealthcare.doctorAssistant.Repositories.PatientRepository;
import com.aihealthcare.doctorAssistant.Repositories.PatientResponseRepository;
import com.aihealthcare.doctorAssistant.Service.PatientResponseService;

@Service
public class PatientResponseServiceImpl implements PatientResponseService {

	@Autowired
	PatientResponseRepository patientResponseRepository;
	
	@Autowired
	PatientRepository patientRepository;
	
	@Autowired
	FollowUpQuestionRepository followUpQuestionRepository;
	
	@Override
	public PatientResponse createPatientReposnse(PatientResponse patientResponse) {
		
		Long patientId=patientResponse.getPatient().getPatientId();
		Patient patient=patientRepository.findById(patientId).get();
		patientResponse.setPatient(patient);
		
		Long followUpQuestionId=patientResponse.getFollowUpQuestion().getFollowUpQuestionId();
		FollowUpQuestion fuq=followUpQuestionRepository.findById(followUpQuestionId).get();
		patientResponse.setFollowUpQuestion(fuq);
		
		return patientResponseRepository.save(patientResponse);
	}

	@Override
	public PatientResponse updatePatientReposnse(Long patientResponseId, PatientResponse patientResponse) {

		PatientResponse p=patientResponseRepository.findById(patientResponseId).get();
		p.setAnswer(patientResponse.getAnswer());
		
		Long patientId=patientResponse.getPatient().getPatientId();
		Patient patient=patientRepository.findById(patientId).get();
		p.setPatient(patient);
		
		Long followUpQuestionId=patientResponse.getFollowUpQuestion().getFollowUpQuestionId();
		FollowUpQuestion fuq=followUpQuestionRepository.findById(followUpQuestionId).get();
		p.setFollowUpQuestion(fuq);
		
		
		return patientResponseRepository.save(p);
	}

	@Override
	public String deletePatientResponse(Long patientResponseId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PatientResponse> getPatientReposnseByPatientId(Long patientId) {
		return patientResponseRepository.findByPatientPatientId(patientId);
	}

}
