package com.portalcidadao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portalcidadao.entity.Cidadao;

public interface CidadaoRepository extends JpaRepository<Cidadao, Long> {

	Cidadao findByUsername(String username);

	

}
