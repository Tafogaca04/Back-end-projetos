package com.autopecas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autopecas.entity.Estoque;

public interface EstoqueRepository  extends JpaRepository<Estoque, Long>{

}
