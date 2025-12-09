package com.ferramentas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ferramentas.entity.Login;

public interface LoginRepository  extends JpaRepository<Login,Long>{
	Login findByUsername(String username);
	}
