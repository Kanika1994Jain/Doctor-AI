package com.aihealthcare.doctorAssistant.Entities;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
@Table(name="PatientResponse")

public class PatientResponse {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long patientResponseId;
	
	private String answer;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JsonBackReference(value = "patient-patientresponse")
	private Patient patient;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JsonBackReference(value = "symptom-patientresponse")
	private FollowUpQuestion followUpQuestion;

	public Long getPatientResponseId() {
		return patientResponseId;
	}

	public void setPatientResponseId(Long patientResponseId) {
		this.patientResponseId = patientResponseId;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public FollowUpQuestion getFollowUpQuestion() {
		return followUpQuestion;
	}

	public void setFollowUpQuestion(FollowUpQuestion followUpQuestion) {
		this.followUpQuestion = followUpQuestion;
	}
	
	
	
}
