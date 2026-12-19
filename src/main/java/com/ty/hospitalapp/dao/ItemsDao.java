package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Items;

public interface ItemsDao extends JpaRepository<Items, Integer>{

}
