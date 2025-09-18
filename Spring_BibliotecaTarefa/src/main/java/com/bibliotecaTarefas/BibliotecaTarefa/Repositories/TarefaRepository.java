package com.bibliotecaTarefas.BibliotecaTarefa.Repositories;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository <Tarefa, Long> {
}
