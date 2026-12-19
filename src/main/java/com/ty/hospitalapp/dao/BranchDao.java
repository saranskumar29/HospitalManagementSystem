package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.Branch;

public interface BranchDao extends JpaRepository<Branch, Integer>{

}
