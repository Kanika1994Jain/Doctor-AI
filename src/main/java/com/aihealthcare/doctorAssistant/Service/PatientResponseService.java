package com.aihealthcare.doctorAssistant.Service;

import java.util.List;

import com.aihealthcare.doctorAssistant.Entities.PatientResponse;

public interface PatientResponseService {
	

	public PatientResponse createPatientReposnse(PatientResponse patientResponse);
	public PatientResponse updatePatientReposnse(Long patientResponseId, PatientResponse patientResponse);
	public String deletePatientResponse(Long patientResponseId);
	public List<PatientResponse> getPatientReposnseByPatientId(Long patientId);

}
