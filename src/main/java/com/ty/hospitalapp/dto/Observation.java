package com.ty.hospitalapp.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Observation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int oid;
	private String dname;
	private String robservation;
	@ManyToOne
	@JoinColumn
	private Encounter encounters;

	public int getOid() {
		return oid;
	}

	public void setOid(int oid) {
		this.oid = oid;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public String getRobservation() {
		return robservation;
	}

	public void setRobservation(String robservation) {
		this.robservation = robservation;
	}

	public Encounter getEncounters() {
		return encounters;
	}

	public void setEncounters(Encounter encounters) {
		this.encounters = encounters;
	}

	@Override
	public String toString() {
		return "Observation [oid=" + oid + ", dname=" + dname + ", robservation=" + robservation + ", encounters="
				+ encounters + "]";
	}

}
