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

import com.aihealthcare.doctorAssistant.Entities.Patient;
import com.aihealthcare.doctorAssistant.Service.PatientService;

@RestController
@RequestMapping("doctorAI/patient")
public class PatientController {

	@Autowired
	PatientService patientService;
	
	@PostMapping("/createPatient")
	public Patient createPatient(@RequestBody Patient patient)
	{
		return patientService.createPatient(patient);
	}
	@PutMapping("/updatePAtient/{patientId}")
	public Patient updatePatient(@PathVariable Long patientId, @RequestBody Patient patient)
	{
		return patientService.updatePatient(patientId, patient);
	}
	
	@DeleteMapping("/deletePatient/{patientId}")
	public String deletePatient(@PathVariable Long patientId)
	{
		return patientService.deletePatient(patientId);
	}
	
	@GetMapping("/getPatient")
	public List<Patient> getAllPatient()
	{
		return patientService.getAllPatient();
	}
	
	@GetMapping("/getPatientById/{patientId}")
	public Patient getPatientById(@PathVariable Long patientId)
	{
		return patientService.getPatientById(patientId);
	}
}
