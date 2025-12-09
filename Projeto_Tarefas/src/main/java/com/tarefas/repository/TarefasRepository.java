package com.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tarefas.entity.Tarefas;


public interface TarefasRepository extends JpaRepository<Tarefas, Long> {

}