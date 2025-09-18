package com.bibliotecaTarefas.BibliotecaTarefa.Service;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Pessoa;
import com.bibliotecaTarefas.BibliotecaTarefa.Models.Tarefa;
import com.bibliotecaTarefas.BibliotecaTarefa.Repositories.PessoaRepository;
import com.bibliotecaTarefas.BibliotecaTarefa.Repositories.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {
    private TarefaRepository tarefaRepository;
    private PessoaRepository pessoaRepository;

    public TarefaService(TarefaRepository tarefaRepository, PessoaRepository pessoaRepository) {
        this.tarefaRepository = tarefaRepository;
        this.pessoaRepository = pessoaRepository;
    }

    public List<Tarefa> findAll() {
        return tarefaRepository.findAll();
    }

    public Tarefa create(Tarefa tarefa) {
        if (tarefa.getStatus() == null) {
            tarefa.setStatus(Tarefa.Status.PENDENTE);
        }
        if (tarefa.getPessoa() != null && tarefa.getPessoa().getId() != null) {
            Pessoa pessoa = pessoaRepository.findById(tarefa.getPessoa().getId())
                    .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
            tarefa.setPessoa(pessoa);
        } else {
            tarefa.setPessoa(null);
        }
        return tarefaRepository.save(tarefa);
    }

    public Tarefa findById(Long id) {
        return tarefaRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrada"));
    }

    public Tarefa update(Long id, Tarefa tarefaAtualizada) {
        Tarefa tarefa = findById(id);

        tarefa.setTitulo(tarefaAtualizada.getTitulo());
        tarefa.setDescricao(tarefaAtualizada.getDescricao());
        tarefa.setDataCriacao(tarefaAtualizada.getDataCriacao());
        tarefa.setPrazo(tarefaAtualizada.getPrazo());
        tarefa.setStatus(tarefaAtualizada.getStatus());

        if (tarefaAtualizada.getPessoa() != null && tarefaAtualizada.getPessoa().getId() != null) {
            Pessoa pessoa = pessoaRepository.findById(tarefaAtualizada.getPessoa().getId())
                    .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
            tarefa.setPessoa(pessoa);
        } else {
            tarefa.setPessoa(null);
        }

        return tarefaRepository.save(tarefa);
    }

    public void delete(Long id) {
        Tarefa tarefa = findById(id);
        tarefaRepository.delete(tarefa);
    }

}

