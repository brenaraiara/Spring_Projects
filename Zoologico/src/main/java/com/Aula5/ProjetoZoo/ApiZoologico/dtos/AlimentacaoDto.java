package com.Aula5.ProjetoZoo.ApiZoologico.dtos;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Alimentacao.TipoComida;

public record AlimentacaoDto(
    Long id,
    TipoComida tipoComida,
    double quantidadeDiaria,
    Long animalId
) {}