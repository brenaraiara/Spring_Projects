package com.aula.projeto03.services;

import com.aula.projeto03.models.Periodo;
import com.aula.projeto03.repositories.PeriodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeriodoService {
    private PeriodoRepository periodoRepository;

    public PeriodoService(PeriodoRepository periodoRepository){
        this.periodoRepository = periodoRepository;
    }

    public List<Periodo> findAll(){
        return periodoRepository.findAll();
    }
    public Periodo create (Periodo periodo){
        return periodoRepository.save(periodo);
    }
    public Periodo findById(Long id){
        return periodoRepository.findById(id).orElseThrow(()->new RuntimeException("Não encontrado"));
    }
    public Periodo update (Long id, Periodo periodoAtualizado){
        Periodo periodo = findById(id);
        periodo.setNome(periodoAtualizado.getNome());
        return periodoRepository.save(periodo);
    }
    public void delete(Long id){
        Periodo periodo = findById(id);
        periodoRepository.delete(periodo);
    }
}
