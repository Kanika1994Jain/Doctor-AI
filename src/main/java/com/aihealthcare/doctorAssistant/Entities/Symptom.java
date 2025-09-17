package com.aihealthcare.doctorAssistant.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name="Symptom")
public class Symptom {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long symptomId;
	private String symptom;
	
	public Symptom() {
    }
	
	public Long getSymptomId() {
		return symptomId;
	}

	public void setSymptomId(Long symptomId) {
		this.symptomId = symptomId;
	}

	public String getSymptom() {
		return symptom;
	}

	public void setSymptom(String symptom) {
		this.symptom = symptom;
	}

	public List<FollowUpQuestion> getFollowUpQuestion() {
		return followUpQuestion;
	}

	public void setFollowUpQuestion(List<FollowUpQuestion> followUpQuestion) {
		this.followUpQuestion = followUpQuestion;
	}

	public List<Patient> getPatient() {
		return patient;
	}

	public void setPatient(List<Patient> patient) {
		this.patient = patient;
	}

	@OneToMany(mappedBy="symptom", cascade=CascadeType.ALL)
	@JsonManagedReference(value = "symptom-followupquestions")
	private List<FollowUpQuestion> followUpQuestion;
	
	@OneToMany(mappedBy="symptom", cascade=CascadeType.ALL)
	@JsonManagedReference(value = "symptom-patients")
	private List<Patient> patient;
	
}
