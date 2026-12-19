package com.ty.hospitalapp.dto;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Encounter {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int eid;
	private String reason;
	private String dateofadmit;
	private String discharge;
	@OneToMany(mappedBy = "encounters")
	private List<Observation> observations;
	@OneToOne
	@JoinColumn
	private Person persons;
	@ManyToOne
	@JoinColumn
	private Branch branchs;
	@OneToMany(mappedBy = "encounters")
	private List<MedOrder> medOrders;

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getDateofadmit() {
		return dateofadmit;
	}

	public void setDateofadmit(String dateofadmit) {
		this.dateofadmit = dateofadmit;
	}

	public String getDischarge() {
		return discharge;
	}

	public void setDischarge(String discharge) {
		this.discharge = discharge;
	}

	public List<Observation> getObservations() {
		return observations;
	}

	public void setObservations(List<Observation> observations) {
		this.observations = observations;
	}

	public Person getPersons() {
		return persons;
	}

	public void setPersons(Person persons) {
		this.persons = persons;
	}

	public Branch getBranchs() {
		return branchs;
	}

	public void setBranchs(Branch branchs) {
		this.branchs = branchs;
	}

	public List<MedOrder> getMedOrders() {
		return medOrders;
	}

	public void setMedOrders(List<MedOrder> medOrders) {
		this.medOrders = medOrders;
	}

	@Override
	public String toString() {
		return "Encounter [eid=" + eid + ", reason=" + reason + ", dateofadmit=" + dateofadmit + ", discharge="
				+ discharge + ", observations=" + observations + ", persons=" + persons + ", branchs=" + branchs
				+ ", medOrders=" + medOrders + "]";
	}

}
