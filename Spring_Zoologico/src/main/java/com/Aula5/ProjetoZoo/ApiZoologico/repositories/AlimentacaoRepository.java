package com.Aula5.ProjetoZoo.ApiZoologico.repositories;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Alimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlimentacaoRepository extends JpaRepository<Alimentacao, Long> {

    @Query("SELECT a FROM Alimentacao a WHERE a.tipoComida = :tipo")
    List<Alimentacao> findByTipoComida(@Param("tipo") Alimentacao.TipoComida tipo);

    List<Alimentacao> findByAnimalId(Long animalId);
}
