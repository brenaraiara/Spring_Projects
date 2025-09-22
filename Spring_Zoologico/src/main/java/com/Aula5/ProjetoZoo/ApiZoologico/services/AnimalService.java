package com.Aula5.ProjetoZoo.ApiZoologico.services;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.AnimalDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Cuidador;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Habitat;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.AnimalRepository;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.CuidadorRepository;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.HabitatRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final HabitatRepository habitatRepository;
    private final CuidadorRepository cuidadorRepository;
    private final EmailService emailService;

    public AnimalService(AnimalRepository animalRepository,
                         HabitatRepository habitatRepository,
                         CuidadorRepository cuidadorRepository,
                         EmailService emailService) {
        this.animalRepository = animalRepository;
        this.habitatRepository = habitatRepository;
        this.cuidadorRepository = cuidadorRepository;
        this.emailService = emailService;
    }

    public List<Animal> findAll() {
        return animalRepository.findAll();
    }

    public Animal findById(Long id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Animal não encontrado"));
    }

    public Animal create(AnimalDto dto) {
        if (dto.cuidadorId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cada animal deve ter pelo menos um cuidador associado");
        }

        Habitat habitat = habitatRepository.findById(dto.habitatId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Habitat não encontrado"));

        Cuidador cuidador = cuidadorRepository.findById(dto.cuidadorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuidador não encontrado"));

        long existentes = animalRepository.countByHabitatId(habitat.getId());
        if (existentes >= habitat.getCapacidadeMaxima()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Habitat atingiu sua capacidade máxima de animais");
        }

        Animal animal = new Animal();
        animal.setNome(dto.nome());
        animal.setEspecie(dto.especie());
        animal.setIdade(dto.idade());
        animal.setHabitat(habitat);
        animal.setCuidador(cuidador);

        Animal salvo = animalRepository.save(animal);
        return salvo;
    }

    public Animal update(Long id, AnimalDto dto) {
        Animal animal = findById(id);

        if (dto.cuidadorId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cada animal deve ter pelo menos um cuidador associado");
        }

        Habitat novoHabitat = habitatRepository.findById(dto.habitatId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Habitat não encontrado"));

        Cuidador cuidador = cuidadorRepository.findById(dto.cuidadorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cuidador não encontrado"));

        if (animal.getHabitat() == null || !animal.getHabitat().getId().equals(novoHabitat.getId())) {
            long existentes = animalRepository.countByHabitatId(novoHabitat.getId());
            if (existentes >= novoHabitat.getCapacidadeMaxima()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Novo habitat atingiu sua capacidade máxima de animais");
            }
        }

        animal.setNome(dto.nome());
        animal.setEspecie(dto.especie());
        animal.setIdade(dto.idade());
        animal.setHabitat(novoHabitat);
        animal.setCuidador(cuidador);

        Animal atualizado = animalRepository.save(animal);

        try {
            emailService.sendAnimalUpdatedEmail(cuidador, atualizado);
        } catch (Exception e) {

        }

        return atualizado;
    }

    public void delete(Long id) {
        Animal animal = findById(id);
        animalRepository.delete(animal);
    }

    public List<Animal> findByEspecie(String especie) {
        return animalRepository.findByEspecieContainingIgnoreCase(especie);
    }

    public List<Animal> findByNome(String nome) {
        return animalRepository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Animal> findByIdadeBetween(int idadeMin, int idadeMax) {
        return animalRepository.findByIdadeBetween(idadeMin, idadeMax);
    }
}
