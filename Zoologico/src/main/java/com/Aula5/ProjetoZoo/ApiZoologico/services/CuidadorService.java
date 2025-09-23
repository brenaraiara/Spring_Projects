package com.Aula5.ProjetoZoo.ApiZoologico.services;

import com.Aula5.ProjetoZoo.ApiZoologico.dtos.CuidadorDto;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Cuidador;
import com.Aula5.ProjetoZoo.ApiZoologico.models.Turno;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.CuidadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuidadorService {
    private final CuidadorRepository cuidadorRepository;

    private CuidadorDto toDto(Cuidador c) {
        return new CuidadorDto(
                c.getId(),
                c.getNome(),
                c.getEspecialidade(),
                c.getTurno(),
                c.getEmail()
        );
    }

    private Cuidador toEntity(CuidadorDto dto) {
        return Cuidador.builder()
                .id(dto.id())
                .nome(dto.nome())
                .especialidade(dto.especialidade())
                .turno(dto.turno())
                .email(dto.email())
                .build();
    }

    public List<CuidadorDto> listAll() {
        return cuidadorRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CuidadorDto findById(Long id) {
        Cuidador c = cuidadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuidador não encontrado"));
        return toDto(c);
    }

    public CuidadorDto create(CuidadorDto dto) {
        cuidadorRepository.findByEmail(dto.email())
                .ifPresent(c -> {
                    throw new RuntimeException("Email já cadastrado para outro cuidador");
                });

        Cuidador c = toEntity(dto);
        Cuidador salvo = cuidadorRepository.save(c);
        return toDto(salvo);
    }

    public CuidadorDto update(Long id, CuidadorDto dto) {
        Cuidador existente = cuidadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuidador não encontrado"));

        existente.setNome(dto.nome());
        existente.setEspecialidade(dto.especialidade());
        existente.setTurno(dto.turno());
        existente.setEmail(dto.email());

        Cuidador atualizado = cuidadorRepository.save(existente);
        return toDto(atualizado);
    }

    public void delete(Long id) {
        Cuidador cuidadorExistente = cuidadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuidador não encontrado"));
        cuidadorRepository.delete(cuidadorExistente);
    }

    public List<CuidadorDto> buscarPorEspecialidade(String especialidade) {
        return cuidadorRepository.findByEspecialidade(especialidade)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<CuidadorDto> buscarPorTurno(Turno turno) {
        return cuidadorRepository.findByTurno(turno)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<CuidadorDto> filtrarCuidadores(String especialidade, Turno turno) {
        List<Cuidador> cuidadores;

        if (especialidade != null && turno != null) {
            cuidadores = cuidadorRepository.findByEspecialidadeAndTurno(especialidade, turno);
        } else if (especialidade != null) {
            cuidadores = cuidadorRepository.findByEspecialidade(especialidade);
        } else if (turno != null) {
            cuidadores = cuidadorRepository.findByTurno(turno);
        } else {
            cuidadores = cuidadorRepository.findAll();
        }

        return cuidadores.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

}