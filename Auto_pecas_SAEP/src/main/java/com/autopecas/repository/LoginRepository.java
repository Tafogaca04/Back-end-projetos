package com.autopecas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autopecas.entity.Login;


public interface LoginRepository extends JpaRepository<Login, Long>{
Login findByUsername(String username);
}
