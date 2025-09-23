package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Habitat;
import com.Aula5.ProjetoZoo.ApiZoologico.services.HabitatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/habitat")
@RequiredArgsConstructor
public class HabitatController {

    private final HabitatService habitatService;

    @Operation(
            summary = "Lista todos os habitats ou filtra por tipo ou nome",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de habitats",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Habitat.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhum habitat encontrado", content = @Content)
            }
    )
    @GetMapping
    public ResponseEntity<List<Habitat>> listAll(
            @Parameter(description = "Tipo do habitat") @RequestParam(required = false) String tipo,
            @Parameter(description = "Nome do habitat") @RequestParam(required = false) String nome) {
        List<Habitat> habitats;
        if (tipo != null) {
            habitats = habitatService.findByTipo(tipo);
        } else if (nome != null) {
            habitats = habitatService.findByNome(nome);
        } else {
            habitats = habitatService.findAll();
        }
        return ResponseEntity.ok(habitats);
    }

    @Operation(
            summary = "Busca um habitat pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Habitat encontrado",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Habitat.class))),
                    @ApiResponse(responseCode = "404", description = "Habitat não encontrado", content = @Content)
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {
        try {
            Habitat habitat = habitatService.findById(id);
            return ResponseEntity.ok(habitat);
        } catch (RuntimeException e) {
            return buildErrorResponse("Habitat não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Adiciona um novo habitat",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Habitat criado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Habitat.class))),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
            }
    )
    @PostMapping
    public ResponseEntity<Habitat> create(@RequestBody Habitat habitat) {
        Habitat criado = habitatService.create(habitat);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @Operation(
            summary = "Atualiza um habitat pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Habitat atualizado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Habitat.class))),
                    @ApiResponse(responseCode = "404", description = "Habitat não encontrado", content = @Content)
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Habitat habitat) {
        try {
            Habitat atualizado = habitatService.update(id, habitat);
            return ResponseEntity.ok(atualizado);
        } catch (RuntimeException e) {
            return buildErrorResponse("Habitat não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Remove um habitat pelo ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Habitat removido com sucesso", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Habitat não encontrado", content = @Content)
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        habitatService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<Map<String, Object>> buildErrorResponse(String error, String message, HttpStatus status) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
