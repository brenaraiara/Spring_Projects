package com.bibliotecaTarefas.BibliotecaTarefa.Repositories;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository <Pessoa, Long>{
}
