package com.aihealthcare.doctorAssistant.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aihealthcare.doctorAssistant.Entities.FollowUpQuestion;

public interface FollowUpQuestionRepository extends JpaRepository<FollowUpQuestion, Long> {

	List<FollowUpQuestion> findBySymptom_SymptomIdAndCategory(Long symptomId, String category);
	List<FollowUpQuestion> findBySymptom_SymptomId(Long symptomId);

}
