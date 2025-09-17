package com.aihealthcare.doctorAssistant.Service;

import java.util.List;

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;

public interface FollowUpQuestionService {

	public FollowUpQuestion createFollowUpQuestion(FollowUpQuestion followUpQuestion);
	public FollowUpQuestion updateFollowUpQuestion(Long followUpQuestionId, FollowUpQuestion followUpQuestion);
	public String deleteFollowUpQuestion(Long followUpQuestionId);
	public List<FollowUpQuestion> getBySymptomAndCategory(Long SymptomId,String Category);
	public List<FollowUpQuestion> getBySymptom(Long symptomId);
}
