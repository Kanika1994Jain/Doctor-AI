package com.aihealthcare.doctorAssistant.Service;

import java.util.List;

import com.aihealthcare.doctorAssistant.Entities.Patient;

public interface PatientService {

	public Patient createPatient(Patient patient);
	public Patient updatePatient(Long patientId, Patient patient);
	public String deletePatient(Long patientId);
	public List<Patient> getAllPatient();
	public Patient getPatientById(Long patientId);
}
