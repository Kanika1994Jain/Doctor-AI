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
@Table(name="Patient")

public class Patient {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long patientId;
	
	private String name;
	
	private String email;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JsonBackReference(value = "symptom-patients")
	private Symptom symptom;
	
	@OneToMany(mappedBy="patient", cascade=CascadeType.ALL)
	@JsonManagedReference(value = "patient-patientresponse")
	private List<PatientResponse> patientResponse;

	public Long getPatientId() {
		return patientId;
	}

	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Symptom getSymptom() {
		return symptom;
	}

	public void setSymptom(Symptom symptom) {
		this.symptom = symptom;
	}

	public List<PatientResponse> getPatientResponse() {
		return patientResponse;
	}

	public void setPatientResponse(List<PatientResponse> patientResponse) {
		this.patientResponse = patientResponse;
	}
	
}
