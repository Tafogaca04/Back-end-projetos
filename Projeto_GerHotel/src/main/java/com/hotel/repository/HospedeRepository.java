package com.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.entity.Hospede;

public interface HospedeRepository extends JpaRepository<Hospede, Long> {

}
