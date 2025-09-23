package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.CuidadorDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Turno;
import com.Aula5.ProjetoZoo.ApiZoologico.services.CuidadorService;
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
@RequestMapping("/cuidador")
@RequiredArgsConstructor
public class CuidadorController {

    private final CuidadorService cuidadorService;

    @Operation(
            summary = "Lista todos os cuidadores ou filtra por especialidade e turno",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de cuidadores",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CuidadorDto.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhum cuidador encontrado", content = @Content)
            }
    )
    @GetMapping
    public List<CuidadorDto> listAll(
            @Parameter(description = "Especialidade do cuidador") @RequestParam(required = false) String especialidade,
            @Parameter(description = "Turno do cuidador") @RequestParam(required = false) Turno turno) {
        return cuidadorService.filtrarCuidadores(especialidade, turno);
    }

    @Operation(
            summary = "Busca um cuidador pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cuidador encontrado",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CuidadorDto.class))),
                    @ApiResponse(responseCode = "404", description = "Cuidador não encontrado", content = @Content)
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<CuidadorDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cuidadorService.findById(id));
    }

    @Operation(
            summary = "Adiciona um novo cuidador",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Cuidador criado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CuidadorDto.class))),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
            }
    )
    @PostMapping
    public ResponseEntity<CuidadorDto> create(@RequestBody CuidadorDto cuidador) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuidadorService.create(cuidador));
    }

    @Operation(
            summary = "Atualiza um cuidador pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Cuidador atualizado com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = CuidadorDto.class))),
                    @ApiResponse(responseCode = "404", description = "Cuidador não encontrado", content = @Content)
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CuidadorDto cuidador) {
        try {
            return ResponseEntity.ok(cuidadorService.update(id, cuidador));
        } catch (RuntimeException e) {
            return buildErrorResponse("Cuidador não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Remove um cuidador pelo ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Cuidador removido com sucesso", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Cuidador não encontrado", content = @Content)
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cuidadorService.delete(id);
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
