package com.venda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venda.entity.Venda;

public interface VendaRepository extends JpaRepository<Venda, Long> {

}
