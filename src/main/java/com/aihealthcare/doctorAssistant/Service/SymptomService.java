package com.aihealthcare.doctorAssistant.Service;

import java.util.List;

import com.aihealthcare.doctorAssistant.Entities.Symptom;

public interface SymptomService {

	public Symptom createSymptom(Symptom symptom);
	public Symptom updateSymptom(Long symptomId, Symptom symptom);
	public List<Symptom> getAllSymptoms();
	public String deleteSymptom(Long symptomId);
	public Symptom findSymptomById(Long symptomId);
	public Symptom findBySymptom(String symptom);
}
