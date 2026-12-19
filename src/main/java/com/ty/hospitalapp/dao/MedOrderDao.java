package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.MedOrder;

public interface MedOrderDao extends JpaRepository<MedOrder, Integer>{

}
