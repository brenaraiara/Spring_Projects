package com.Aula5.ProjetoZoo.ApiZoologico.dtos;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Alimentacao.TipoComida;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlimentacaoDto {
    private Long id;
    private TipoComida tipoComida;
    private double quantidadeDiaria;
    private Long animalId;
}