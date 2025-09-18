package com.bibliotecaTarefas.BibliotecaTarefa.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String titulo;
    private String descricao;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataCriacao;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate prazo;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;

    public enum Status {
        PENDENTE,
        EM_ANDAMENTO,
        CONCLUIDA
    }
    @PrePersist
    public void prePersist() {
        this.dataCriacao = LocalDate.now();
    }
}



