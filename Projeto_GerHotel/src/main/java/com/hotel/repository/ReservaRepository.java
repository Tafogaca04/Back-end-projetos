package com.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

}
