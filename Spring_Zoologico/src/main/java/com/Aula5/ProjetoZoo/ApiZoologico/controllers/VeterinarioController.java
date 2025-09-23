package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Veterinario;
import com.Aula5.ProjetoZoo.ApiZoologico.services.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/veterinario")
public class VeterinarioController {

    private final VeterinarioService veterinarioService;

    public VeterinarioController(VeterinarioService veterinarioService) {
        this.veterinarioService = veterinarioService;
    }

    @Operation(
            summary = "Lista todos os veterinários",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de veterinários",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Veterinario.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhum veterinário encontrado", content = @Content)
            }
    )
    @GetMapping
    public ResponseEntity<List<Veterinario>> getAll() {
        return ResponseEntity.ok(veterinarioService.findAll());
    }

    @Operation(
            summary = "Busca um veterinário pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Veterinário encontrado",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Veterinario.class))),
                    @ApiResponse(responseCode = "404", description = "Veterinário não encontrado", content = @Content)
            }
    )

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(veterinarioService.findById(id));
        } catch (RuntimeException e) {
            return buildErrorResponse("Veterinário não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @Operation(
            summary = "Filtrar veterinários por especialidade",
            description = "Retorna todos os veterinários que possuem a especialidade informada",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de veterinários encontrada",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Veterinario.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhum veterinário encontrado", content = @Content)
            }
    )
    @GetMapping("/filtro")
    public ResponseEntity<List<Veterinario>> buscarPorEspecialidade(
            @Parameter(description = "Especialidade do veterinário para filtrar", example = "Felinos")
            @RequestParam String especialidade) {

        List<Veterinario> veterinarios = veterinarioService.findByEspecialidade(especialidade);

        if (veterinarios.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(veterinarios);
    }

    @Operation(
            summary = "Adiciona um novo veterinário",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Veterinário criado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Veterinario.class))),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
            }
    )
    @PostMapping
    public ResponseEntity<Veterinario> add(@RequestBody Veterinario veterinario) {
        Veterinario novoVeterinario = veterinarioService.create(veterinario);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoVeterinario);
    }

    @Operation(
            summary = "Atualiza um veterinário pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Veterinário atualizado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Veterinario.class))),
                    @ApiResponse(responseCode = "404", description = "Veterinário não encontrado", content = @Content)
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Veterinario veterinario) {
        try {
            return ResponseEntity.ok(veterinarioService.update(id, veterinario));
        } catch (RuntimeException e) {
            return buildErrorResponse("Veterinário não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Remove um veterinário pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Veterinário removido com sucesso", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Veterinário não encontrado", content = @Content)
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try{
            veterinarioService.delete(id);
            return ResponseEntity.ok("Veterinário removido com sucesso");
        }catch (RuntimeException e){
            return buildErrorResponse("Veterinário não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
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
