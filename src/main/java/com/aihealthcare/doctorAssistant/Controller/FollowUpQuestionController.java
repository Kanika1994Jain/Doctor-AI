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

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;
import com.aihealthcare.doctorAssistant.Service.FollowUpQuestionService;

@RestController
@RequestMapping("doctorAI/followUpQuestion")
public class FollowUpQuestionController {

	@Autowired
	FollowUpQuestionService followUpQuestionService;
	
	@PostMapping("/createFollowUpQuestion")
	public FollowUpQuestion createFollowUpQuestion(@RequestBody FollowUpQuestion followUpQuestion)
	{
		return followUpQuestionService.createFollowUpQuestion(followUpQuestion);
	}
	
	@PutMapping("/updateFollowUpQuestion/{followUpQuestionId}")
	public FollowUpQuestion updateFollowUpQuestion(@PathVariable Long followUpQuestionId, @RequestBody FollowUpQuestion followUpQuestion)
	{
		return followUpQuestionService.updateFollowUpQuestion(followUpQuestionId, followUpQuestion);
	}
	
	@DeleteMapping("/deleteFollowUpQuestion/{followUpQuestionId}")
	public String deleteFollowUpQuestion(@PathVariable Long followUpQuestionId) {
		return followUpQuestionService.deleteFollowUpQuestion(followUpQuestionId);
	}
	
	@GetMapping("/getBySymptomAndCategory/{symptomId}/{category}")
	public List<FollowUpQuestion> getBySymptomAndCategory(@PathVariable Long symptomId, @PathVariable String category)
	{
		return followUpQuestionService.getBySymptomAndCategory(symptomId, category);
	}
	
	@GetMapping("/getBySymptom/{symptomId}")
	public List<FollowUpQuestion> getBySymptom(@PathVariable Long symptomId)
	{
		return followUpQuestionService.getBySymptom(symptomId);
	}
}
