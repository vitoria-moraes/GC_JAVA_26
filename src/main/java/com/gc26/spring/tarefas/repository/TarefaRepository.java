package com.gc26.spring.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gc26.spring.tarefas.entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
