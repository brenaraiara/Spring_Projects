package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.AnimalDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Animal;
import com.Aula5.ProjetoZoo.ApiZoologico.services.AnimalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

    @Operation(
            summary = "Lista todos os animais ou filtra por parâmetros",
            description = "Retorna todos os animais cadastrados ou filtra por espécie, nome ou idade",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de animais",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = Animal.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhum animal encontrado", content = @Content)
            }
    )

    @GetMapping
    public ResponseEntity<List<Animal>> getAll(
            @Parameter(description = "Espécie do animal") @RequestParam(required = false) String especie,
            @Parameter(description = "Nome do animal") @RequestParam(required = false) String nome,
            @Parameter(description = "Idade mínima") @RequestParam(required = false) Integer idadeMin,
            @Parameter(description = "Idade máxima") @RequestParam(required = false) Integer idadeMax
    ) {
        if (especie != null) return ResponseEntity.ok(animalService.findByEspecie(especie));
        if (nome != null) return ResponseEntity.ok(animalService.findByNome(nome));
        if (idadeMin != null && idadeMax != null) return ResponseEntity.ok(animalService.findByIdadeBetween(idadeMin, idadeMax));

        return ResponseEntity.ok(animalService.findAll());
    }

    @Operation(
            summary = "Busca um animal pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Animal encontrado",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = Animal.class))),
                    @ApiResponse(responseCode = "404", description = "Animal não encontrado", content = @Content)
            }
    )

    @GetMapping("/{id}")
    public ResponseEntity<Animal> getById(@PathVariable Long id) {
        return ResponseEntity.ok(animalService.findById(id));
    }

    @Operation(
            summary = "Adiciona um novo animal",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Animal criado com sucesso",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = Animal.class))),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
            }
    )

    @PostMapping
    public ResponseEntity<Animal> add(@RequestBody AnimalDto dto) {
        Animal animal = animalService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(animal);
    }

    @Operation(
            summary = "Atualiza os dados de um animal pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Animal atualizado com sucesso",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(implementation = Animal.class))),
                    @ApiResponse(responseCode = "404", description = "Animal não encontrado", content = @Content)
            }
    )

    @PutMapping("/{id}")
    public ResponseEntity<Animal> update(@PathVariable Long id, @RequestBody AnimalDto dto) {
        Animal animal = animalService.update(id, dto);
        return ResponseEntity.ok(animal);
    }

    @Operation(
            summary = "Remove um animal pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Animal removido com sucesso", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Animal não encontrado", content = @Content)
            }
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        animalService.delete(id);
        return ResponseEntity.ok("Animal removido com sucesso!");
    }
}
