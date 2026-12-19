package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Hospital;

public interface HospitalDao extends JpaRepository<Hospital, Integer>{

}
