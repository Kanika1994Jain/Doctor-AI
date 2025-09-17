package com.aihealthcare.doctorAssistant.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aihealthcare.doctorAssistant.Entities.Symptom;

public interface SymptomRepository extends JpaRepository<Symptom,Long> {

	// Custom finder method based on "symptom" field
    Symptom findBySymptom(String symptom);
}
