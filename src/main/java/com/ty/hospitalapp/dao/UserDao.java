package com.ty.hospitalapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.hospitalapp.dto.User;

public interface UserDao extends JpaRepository<User, Integer>{

}
