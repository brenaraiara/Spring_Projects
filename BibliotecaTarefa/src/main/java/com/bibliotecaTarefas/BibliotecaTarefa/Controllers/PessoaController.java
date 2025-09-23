package com.bibliotecaTarefas.BibliotecaTarefa.Controllers;

import com.bibliotecaTarefas.BibliotecaTarefa.Models.Pessoa;
import com.bibliotecaTarefas.BibliotecaTarefa.Service.PessoaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {
    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService){
        this.pessoaService = pessoaService;
    }
    @GetMapping
    public ResponseEntity<List<Pessoa>>getAll(){
        return ResponseEntity.ok(pessoaService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?>getById(@PathVariable Long id){
        try{
            return ResponseEntity.ok(pessoaService.findById(id));
        }catch (RuntimeException e){
            return buildErrorResponse("Pessoa não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping
    public ResponseEntity<Pessoa>add(@RequestBody Pessoa pessoa){
        Pessoa novaPessoa = pessoaService.create(pessoa);
        return ResponseEntity.ok(novaPessoa);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa>update(@PathVariable Long id, @RequestBody Pessoa pessoa){
        Pessoa updatePessoa = pessoaService.update(id, pessoa);
        if (updatePessoa != null){
            return ResponseEntity.ok(updatePessoa);
        }
        return ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?>delete(@PathVariable Long id){
        try {
            pessoaService.delete(id);
            return ResponseEntity.ok("Pessoa removida com sucesso!");
        }catch (RuntimeException e){
            return buildErrorResponse ("Pessoa não encontrada", e.getMessage(), HttpStatus.NOT_FOUND);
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
