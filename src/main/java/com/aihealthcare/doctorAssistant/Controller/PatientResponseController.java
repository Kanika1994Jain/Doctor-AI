package com.aihealthcare.doctorAssistant.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aihealthcare.doctorAssistant.Entities.PatientResponse;
import com.aihealthcare.doctorAssistant.Service.PatientResponseService;

@RestController
@RequestMapping("doctorAI/patientResponse")
public class PatientResponseController {

	@Autowired
	PatientResponseService patientResponseService;
	
	@PostMapping("/createPatientReponse")
	public PatientResponse createPatientReposnse(@RequestBody PatientResponse patientResponse)
	{
		return patientResponseService.createPatientReposnse(patientResponse);
	}
	
	@PutMapping("/updatePatientResponse/{patientResponseId}")
	public PatientResponse updatePatientReposnse(@PathVariable Long patientResponseId, @RequestBody PatientResponse patientResponse)
	{
		return patientResponseService.updatePatientReposnse(patientResponseId, patientResponse);
	}
	
	@DeleteMapping("/deletePatientResponse/{patientReposnseId}")
	public String deletePatientResponse(@PathVariable Long patientResponseId)
	{
		return patientResponseService.deletePatientResponse(patientResponseId);
	}
	
	@GetMapping("/getPatientResponseByPatientId/{patientId}")
	public List<PatientResponse> getPatientReposnseByPatientId(@PathVariable Long patientId)
	{
		return patientResponseService.getPatientReposnseByPatientId(patientId);
	}

}
