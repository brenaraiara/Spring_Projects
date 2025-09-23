package com.Aula5.ProjetoZoo.ApiZoologico.services;

import com.Aula5.ProjetoZoo.ApiZoologico.models.Veterinario;
import com.Aula5.ProjetoZoo.ApiZoologico.repositories.VeterinarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarioService {
    private VeterinarioRepository veterinarioRepository;

    public VeterinarioService(VeterinarioRepository veterinarioRepository) {
        this.veterinarioRepository = veterinarioRepository;
    }

    public List<Veterinario> findAll(){
        return veterinarioRepository.findAll();
    }

    public List<Veterinario> createAll(List<Veterinario> veterinario){
        return veterinarioRepository.saveAll(veterinario);
    }

    public Veterinario create(Veterinario veterinario){
        return  veterinarioRepository.save(veterinario);
    }

    public Veterinario findById(Long id){
        return veterinarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrada"));
    }

    public Veterinario update(Long id, Veterinario veterinarioAtualizado){
        Veterinario veterinario = findById(id);

        if (veterinarioAtualizado.getNome() != null)
            veterinario.setNome(veterinarioAtualizado.getNome());

        if (veterinarioAtualizado.getCrmv() != null)
            veterinario.setCrmv(veterinarioAtualizado.getCrmv());

        if (veterinarioAtualizado.getEspecialidade() != null)
            veterinario.setEspecialidade(veterinarioAtualizado.getEspecialidade());

        return veterinarioRepository.save(veterinario);
    }

    public void delete(Long id){
        Veterinario veterinario = findById(id);
        veterinarioRepository.delete(veterinario);
    }
    public List<Veterinario> findByEspecialidade(String especialidade) {
        return veterinarioRepository.findByEspecialidadeIgnoreCase(especialidade);
    }

}
