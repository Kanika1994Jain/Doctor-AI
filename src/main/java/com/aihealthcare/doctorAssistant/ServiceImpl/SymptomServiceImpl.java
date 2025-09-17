package com.aihealthcare.doctorAssistant.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aihealthcare.doctorAssistant.Entities.Symptom;
import com.aihealthcare.doctorAssistant.Repositories.SymptomRepository;
import com.aihealthcare.doctorAssistant.Service.SymptomService;

@Service
public class SymptomServiceImpl implements SymptomService{
	
	@Autowired
	SymptomRepository symptomRepository;

	@Override
	public Symptom createSymptom(Symptom symptom) {
		return symptomRepository.save(symptom);
	}

	@Override
	public Symptom updateSymptom(Long symptomId, Symptom symptom) {

		Symptom s=symptomRepository.getById(symptomId);
		s.setSymptom(symptom.getSymptom());
		symptomRepository.save(s);
		return null;
	}

	@Override
	public List<Symptom> getAllSymptoms() {
		return symptomRepository.findAll();
	}

	@Override
	public String deleteSymptom(Long symptomId) {
		
		return null;
	}

	@Override
	public Symptom findSymptomById(Long symptomId) {
		return symptomRepository.findById(symptomId).get();
	}

	@Override
	public Symptom findBySymptom(String symptom) {
		return symptomRepository.findBySymptom(symptom);
	}

	
}
