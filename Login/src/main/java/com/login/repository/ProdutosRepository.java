package com.login.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
