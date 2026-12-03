package com.gc26.spring.tarefas.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.gc26.spring.tarefas.entity.Tarefa;
import com.gc26.spring.tarefas.repository.TarefaRepository;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @Transactional
    public Tarefa criar(Tarefa tarefa) {
        if (tarefa == null || tarefa.getTitulo() == null || tarefa.getTitulo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O título da tarefa é obrigatório.");
        }
        if (tarefa.getPrioridade() != null && (tarefa.getPrioridade() < 1 || tarefa.getPrioridade() > 5)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A prioridade deve estar entre 1 e 5.");
        }
        tarefa.setId(null);
        tarefa.setTitulo(tarefa.getTitulo().trim());
        return tarefaRepository.save(tarefa);
    }

    @Transactional(readOnly = true)
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada."));
    }

    @Transactional
    public Tarefa marcarComoConcluida(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setConcluida(true);
        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public void deletar(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }
}
