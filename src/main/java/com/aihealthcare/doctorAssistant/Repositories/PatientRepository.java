package com.aihealthcare.doctorAssistant.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aihealthcare.doctorAssistant.Entities.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long> {

}
