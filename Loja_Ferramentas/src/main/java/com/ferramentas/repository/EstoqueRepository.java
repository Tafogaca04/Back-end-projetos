package com.ferramentas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ferramentas.entity.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long>{

}
