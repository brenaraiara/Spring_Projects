package com.aula.projeto03.controllers;

import com.aula.projeto03.models.Periodo;
import com.aula.projeto03.services.PeriodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/periodo")
public class PeriodoController {
    private final PeriodoService periodoService;

    public PeriodoController(PeriodoService periodoService) {
        this.periodoService = periodoService;
    }

    @GetMapping
    public ResponseEntity<List<Periodo>> getAll() {
        return ResponseEntity.ok(periodoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(periodoService.findById(id));
        } catch (RuntimeException e) {
            return buildErrorResponse("Período não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Periodo> add(@RequestBody Periodo periodo) {
        Periodo novoPeriodo = periodoService.create(periodo);
        return ResponseEntity.ok(novoPeriodo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Periodo> update(@PathVariable Long id, @RequestBody Periodo periodo) {
        Periodo updatedPeriodo = periodoService.update(id, periodo);
        if (updatedPeriodo != null) {
            return ResponseEntity.ok(updatedPeriodo);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            periodoService.delete(id);
            return ResponseEntity.ok("Período removido com sucesso");
        } catch (RuntimeException e) {
            return buildErrorResponse("Período não encontrado", e.getMessage(), HttpStatus.NOT_FOUND);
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
