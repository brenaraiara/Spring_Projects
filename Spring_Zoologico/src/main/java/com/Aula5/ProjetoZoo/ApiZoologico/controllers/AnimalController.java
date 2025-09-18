package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.AnimalDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.services.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animal")
public class AnimalController {
    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public ResponseEntity<List<Animal>> getAll(
            @RequestParam(required = false) String especie,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer idadeMin,
            @RequestParam(required = false) Integer idadeMax
    ) {
        if (especie != null) return ResponseEntity.ok(animalService.findByEspecie(especie));
        if (nome != null) return ResponseEntity.ok(animalService.findByNome(nome));
        if (idadeMin != null && idadeMax != null) return ResponseEntity.ok(animalService.findByIdadeBetween(idadeMin, idadeMax));

        return ResponseEntity.ok(animalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animal> getById(@PathVariable Long id) {
        return ResponseEntity.ok(animalService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Animal> add(@RequestBody AnimalDto dto) {
        Animal animal = animalService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(animal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animal> update(@PathVariable Long id, @RequestBody AnimalDto dto) {
        Animal animal = animalService.update(id, dto);
        return ResponseEntity.ok(animal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        animalService.delete(id);
        return ResponseEntity.ok("Animal removido com sucesso!");
    }
}
