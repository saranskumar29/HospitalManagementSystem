package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Person;

public interface PersonDao extends JpaRepository<Person, Integer>{

}
