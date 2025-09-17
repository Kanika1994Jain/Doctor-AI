package com.aihealthcare.doctorAssistant.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aihealthcare.doctorAssistant.Entities.PatientResponse;

public interface PatientResponseRepository extends JpaRepository<PatientResponse, Long> {

	// Finds all PatientResponse by the patient’s ID
    List<PatientResponse> findByPatientPatientId(Long patientId);
}
