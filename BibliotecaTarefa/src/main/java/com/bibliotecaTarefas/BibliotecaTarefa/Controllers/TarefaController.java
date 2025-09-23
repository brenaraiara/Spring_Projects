package com.bibliotecaTarefas.BibliotecaTarefa.Controllers;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Tarefa;
import com.bibliotecaTarefas.BibliotecaTarefa.Service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/tarefa")
public class TarefaController {
    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }
    @GetMapping
    public ResponseEntity<List<Tarefa>>getAll(){
        return ResponseEntity.ok(tarefaService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?>getById(@PathVariable Long id){
        try{
            return ResponseEntity.ok(tarefaService.findById(id));
        }catch (RuntimeException e){
            return buildErrorResponse("Tarefa não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping
    public ResponseEntity<Tarefa>add(@RequestBody Tarefa tarefa){
        Tarefa novaTarefa = tarefaService.create(tarefa);
        return ResponseEntity.ok(novaTarefa);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa>update(@PathVariable Long id, @RequestBody Tarefa tarefa){
        Tarefa updateTarefa = tarefaService.update(id, tarefa);
        if (updateTarefa != null){
            return ResponseEntity.ok(updateTarefa);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?>delete(@PathVariable Long id){
        try{
            tarefaService.delete(id);
            return ResponseEntity.ok("Tarefa removida com sucesso!");
        }catch (RuntimeException e){
            return buildErrorResponse("Tarefa não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    private ResponseEntity<Map<String, Object>>buildErrorResponse(String error, String message, HttpStatus status){
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", status.value());
        body.put("error", error);
        body.put("message", message);

        return ResponseEntity.status(status).body(body);
    }
}
