package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Observation;

public interface ObservationDao extends JpaRepository<Observation, Integer>{

}
