package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Address;

public interface AddressDao extends JpaRepository<Address, Integer>{

}
