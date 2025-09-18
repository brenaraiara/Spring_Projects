package com.bibliotecaTarefas.BibliotecaTarefa.Service;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Pessoa;
import com.bibliotecaTarefas.BibliotecaTarefa.Repositories.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {
    private PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository){
        this.pessoaRepository= pessoaRepository;
    }
    public List<Pessoa> findAll(){
        return pessoaRepository.findAll();
    }
    public Pessoa create (Pessoa pessoa){
        return pessoaRepository.save(pessoa);
    }
    public Pessoa findById(Long id){
        return pessoaRepository.findById(id).orElseThrow(()->new RuntimeException("Não encontrada"));
    }
    public Pessoa update (Long id, Pessoa pessoaAtualizada){
        Pessoa pessoa = findById(id);
        pessoa.setNome(pessoaAtualizada.getNome());
        return pessoaRepository.save(pessoa);
    }
    public void delete(Long id){
        Pessoa pessoa = findById(id);
        pessoaRepository.delete(pessoa);
    }
}
