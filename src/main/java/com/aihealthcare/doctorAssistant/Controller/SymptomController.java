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

import com.aihealthcare.doctorAssistant.Entities.Symptom;
import com.aihealthcare.doctorAssistant.Service.SymptomService;

@RestController
@RequestMapping("doctorAI/symptom")
public class SymptomController {

	@Autowired
	SymptomService symptomService;
	
	@PostMapping("/createSymptom")
	public Symptom createSymptom(@RequestBody Symptom symptom)
	{
		return symptomService.createSymptom(symptom);
	}
	
	@PutMapping("/updateSymptom/{symptomId}")
	public Symptom updateSymptom(@PathVariable Long symptomId, @RequestBody Symptom symptom) {
		return symptomService.updateSymptom(symptomId, symptom);
	}
	
	@GetMapping("")
	public List<Symptom> getAllSymptoms()
	{
		return symptomService.getAllSymptoms();
	}
	
	@DeleteMapping("/deleteSymptom/{symptomId}")
	public String deleteSymptom(@PathVariable Long symptomId)
	{
		return symptomService.deleteSymptom(symptomId);
	}
	
	@GetMapping("/getSymptomById/{symptomId}")
	public Symptom findSymptomById(@PathVariable Long symptomId)
	{
		return symptomService.findSymptomById(symptomId);
	}
}
