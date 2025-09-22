package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.AlimentacaoDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Alimentacao;
import com.Aula5.ProjetoZoo.ApiZoologico.services.AlimentacaoService;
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
@RequestMapping("/alimentacao")
public class AlimentacaoController {

    private final AlimentacaoService alimentacaoService;

    public AlimentacaoController(AlimentacaoService alimentacaoService) {
        this.alimentacaoService = alimentacaoService;
    }

    @Operation(
            summary = "Lista todas as alimentações ou filtra por tipo de comida ou animal",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de alimentações",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Alimentacao.class))),
                    @ApiResponse(responseCode = "404", description = "Nenhuma alimentação encontrada", content = @Content)
            }
    )
    @GetMapping
    public ResponseEntity<List<Alimentacao>> getAll(
            @Parameter(description = "Tipo de comida") @RequestParam(required = false) String tipoComida,
            @Parameter(description = "ID do animal") @RequestParam(required = false) Long animalId) {

        if (tipoComida != null) {
            return ResponseEntity.ok(alimentacaoService.findByTipoComida(tipoComida));
        } else if (animalId != null) {
            return ResponseEntity.ok(alimentacaoService.findByAnimalId(animalId));
        } else {
            return ResponseEntity.ok(alimentacaoService.findAll());
        }
    }

    @Operation(
            summary = "Busca uma alimentação pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Alimentação encontrada",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Alimentacao.class))),
                    @ApiResponse(responseCode = "404", description = "Alimentação não encontrada", content = @Content)
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(alimentacaoService.findById(id));
        } catch (RuntimeException e) {
            return buildErrorResponse("Alimentação não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Adiciona uma nova alimentação",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Alimentação criada com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Alimentacao.class))),
                    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
            }
    )
    @PostMapping
    public ResponseEntity<Alimentacao> add(@RequestBody AlimentacaoDto dto) {
        Alimentacao novaAlimentacao = alimentacaoService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaAlimentacao);
    }

    @Operation(
            summary = "Atualiza uma alimentação pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Alimentação atualizada com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Alimentacao.class))),
                    @ApiResponse(responseCode = "404", description = "Alimentação não encontrada", content = @Content)
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody AlimentacaoDto dto) {
        try {
            Alimentacao atualizada = alimentacaoService.update(id, dto);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return buildErrorResponse("Erro ao atualizar Alimentação", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Remove uma alimentação pelo ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Alimentação removida com sucesso", content = @Content),
                    @ApiResponse(responseCode = "404", description = "Alimentação não encontrada", content = @Content)
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            alimentacaoService.delete(id);
            return ResponseEntity.ok("Alimentação removida com sucesso!");
        } catch (RuntimeException e) {
            return buildErrorResponse("Erro ao remover Alimentação", e.getMessage(), HttpStatus.NOT_FOUND);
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
