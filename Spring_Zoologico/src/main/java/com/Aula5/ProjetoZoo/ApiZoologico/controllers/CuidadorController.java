package com.Aula5.ProjetoZoo.ApiZoologico.controllers;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.CuidadorDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Turno;
import com.Aula5.ProjetoZoo.ApiZoologico.services.CuidadorService;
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

    @GetMapping
    public List<CuidadorDto> listAll(
            @RequestParam(required = false) String especialidade,
            @RequestParam(required = false) Turno turno) {
        return cuidadorService.filtrarCuidadores(especialidade, turno);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuidadorDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cuidadorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CuidadorDto> create(@RequestBody CuidadorDto cuidador) {
        return ResponseEntity.ok(cuidadorService.create(cuidador));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CuidadorDto cuidador) {
        try {
            return ResponseEntity.ok(cuidadorService.update(id, cuidador));

        } catch (RuntimeException e) {

            return buildErrorResponse("Categoria não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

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