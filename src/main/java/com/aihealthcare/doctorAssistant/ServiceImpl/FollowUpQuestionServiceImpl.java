package com.aihealthcare.doctorAssistant.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;
import com.aihealthcare.doctorAssistant.Entities.Symptom;
import com.aihealthcare.doctorAssistant.Repositories.FollowUpQuestionRepository;
import com.aihealthcare.doctorAssistant.Repositories.SymptomRepository;
import com.aihealthcare.doctorAssistant.Service.FollowUpQuestionService;

@Service
public class FollowUpQuestionServiceImpl implements FollowUpQuestionService {

	@Autowired
	FollowUpQuestionRepository followUpQuestionRepository;
	
	@Autowired
	SymptomRepository symptomRepository;
	
	@Override
	public FollowUpQuestion createFollowUpQuestion(FollowUpQuestion followUpQuestion) {
		Long symptomId = followUpQuestion.getSymptom().getSymptomId();
		Symptom existingSymptom = symptomRepository.findById(symptomId).get();
		followUpQuestion.setSymptom(existingSymptom);
		return followUpQuestionRepository.save(followUpQuestion);
	}

	@Override
	public FollowUpQuestion updateFollowUpQuestion(Long followUpQuestionId, FollowUpQuestion followUpQuestion) {
		
		FollowUpQuestion fuq=followUpQuestionRepository.getById(followUpQuestionId);
		fuq.setCategory(followUpQuestion.getCategory());
		fuq.setQuestion(followUpQuestion.getQuestion());
		
		Long symptomId = followUpQuestion.getSymptom().getSymptomId();
        Symptom symptom = symptomRepository.findById(symptomId).get();
		fuq.setSymptom(symptom);
		return followUpQuestionRepository.save(fuq);
	}

	@Override
	public String deleteFollowUpQuestion(Long followUpQuestionId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<FollowUpQuestion> getBySymptomAndCategory(Long SymptomId, String Category) {
		return followUpQuestionRepository.findBySymptom_SymptomIdAndCategory(SymptomId, Category);
	}

	@Override
	public List<FollowUpQuestion> getBySymptom(Long symptomId) {
		return followUpQuestionRepository.findBySymptom_SymptomId(symptomId);
	}

}
