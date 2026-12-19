package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Encounter;

public interface EncounterDao extends JpaRepository<Encounter, Integer>{

}
