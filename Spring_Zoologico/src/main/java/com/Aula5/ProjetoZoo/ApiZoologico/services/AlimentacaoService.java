package com.Aula5.ProjetoZoo.ApiZoologico.services;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.AlimentacaoDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Alimentacao;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.AlimentacaoRepository;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlimentacaoService {

    private final AlimentacaoRepository alimentacaoRepository;
    private final AnimalRepository animalRepository;

    public AlimentacaoService(AlimentacaoRepository alimentacaoRepository, AnimalRepository animalRepository) {
        this.alimentacaoRepository = alimentacaoRepository;
        this.animalRepository = animalRepository;
    }

    public List<Alimentacao> findAll() {
        return alimentacaoRepository.findAll();
    }

    public Alimentacao create(AlimentacaoDto dto) {
        Animal animal = animalRepository.findById(dto.getAnimalId())
                .orElseThrow(() -> new RuntimeException("Animal não encontrado"));

        Alimentacao alimentacao = new Alimentacao();
        alimentacao.setQuantidadeDiaria(dto.getQuantidadeDiaria());
        alimentacao.setTipoComida(dto.getTipoComida());
        alimentacao.setAnimal(animal);

        return alimentacaoRepository.save(alimentacao);
    }

    public Alimentacao update(Long id, AlimentacaoDto dto) {
        Alimentacao alimentacao = alimentacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alimentação não encontrada"));

        Animal animal = animalRepository.findById(dto.getAnimalId())
                .orElseThrow(() -> new RuntimeException("Animal não encontrado"));

        alimentacao.setQuantidadeDiaria(dto.getQuantidadeDiaria());
        alimentacao.setTipoComida(dto.getTipoComida());
        alimentacao.setAnimal(animal);

        return alimentacaoRepository.save(alimentacao);
    }

    public Alimentacao findById(Long id) {
        return alimentacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alimentação não encontrada"));
    }

    public void delete(Long id) {
        Alimentacao alimentacao = findById(id);
        alimentacaoRepository.delete(alimentacao);
    }

    public List<Alimentacao> findByTipoComida(String tipoComida) {
        try {
            Alimentacao.TipoComida tipoEnum = Alimentacao.TipoComida.valueOf(tipoComida.toUpperCase());
            return alimentacaoRepository.findByTipoComida(tipoEnum);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Tipo de comida inválido: " + tipoComida);
        }
    }

    public List<Alimentacao> findByAnimalId(Long animalId) {
        return alimentacaoRepository.findByAnimalId(animalId);
    }
}
