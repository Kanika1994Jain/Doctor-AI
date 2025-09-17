package com.aihealthcare.doctorAssistant.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aihealthcare.doctorAssistant.Entities.Patient;
import com.aihealthcare.doctorAssistant.Entities.Symptom;
import com.aihealthcare.doctorAssistant.Repositories.PatientRepository;
import com.aihealthcare.doctorAssistant.Repositories.SymptomRepository;
import com.aihealthcare.doctorAssistant.Service.PatientService;

@Service
public class PatientServiceImpl implements  PatientService {

	@Autowired
	PatientRepository patientRepository;
	
	@Autowired
	SymptomRepository symptomRepository;
	
	@Override
	public Patient createPatient(Patient patient) {
		Long symptomId = patient.getSymptom().getSymptomId();
		Symptom existingSymptom = symptomRepository.findById(symptomId).get();
		patient.setSymptom(existingSymptom);
		return patientRepository.save(patient);
	}

	@Override
	public Patient updatePatient(Long patientId, Patient patient) {
		Patient p=patientRepository.findById(patientId).get();
		p.setName(patient.getName());
		p.setEmail(patient.getEmail());
		
		Long symptomId = patient.getSymptom().getSymptomId();
		Symptom symptom = symptomRepository.findById(symptomId).get();
		p.setSymptom(symptom);
		return patientRepository.save(p);
	}

	@Override
	public String deletePatient(Long patientId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Patient> getAllPatient() {
		return patientRepository.findAll();
	}

	@Override
	public Patient getPatientById(Long patientId) {
		return patientRepository.findById(patientId).get();
	}

}
