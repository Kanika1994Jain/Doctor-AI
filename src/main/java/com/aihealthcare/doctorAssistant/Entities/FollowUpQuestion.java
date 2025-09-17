package com.aihealthcare.doctorAssistant.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="FollowUpQuestion")

public class FollowUpQuestion {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long followUpQuestionId;
	
	private String category;
	
private String question;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JsonBackReference(value = "symptom-followupquestions")
	private Symptom symptom;
	
	@OneToMany(mappedBy="followUpQuestion", cascade=CascadeType.ALL)
	@JsonManagedReference(value = "symptom-patientresponse")
	private List<PatientResponse> patientResponse;
	
	public Long getFollowUpQuestionId() {
		return followUpQuestionId;
	}

	public void setFollowUpQuestionId(Long followUpQuestionId) {
		this.followUpQuestionId = followUpQuestionId;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public Symptom getSymptom() {
		return symptom;
	}

	public void setSymptom(Symptom symptom) {
		this.symptom = symptom;
	}

	
}
