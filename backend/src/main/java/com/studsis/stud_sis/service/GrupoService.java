package com.studsis.stud_sis.service;

import com.studsis.stud_sis.dto.GrupoRequestDTO;
import com.studsis.stud_sis.dto.GrupoResponseDTO;
import com.studsis.stud_sis.exception.ResourceNotFoundException;
import com.studsis.stud_sis.model.Grupo;
import com.studsis.stud_sis.repository.GrupoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrupoService {

    private final GrupoRepository grupoRepository;

    public GrupoService(GrupoRepository grupoRepository) {
        this.grupoRepository = grupoRepository;
    }

    public List<GrupoResponseDTO> listar() {
        return grupoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public GrupoResponseDTO buscarPorId(Long id) {
        return toResponseDTO(buscarEntidadePorId(id));
    }

    public GrupoResponseDTO criar(GrupoRequestDTO dto) {
        Grupo grupo = Grupo.builder()
                .nome(dto.nome())
                .ativo(dto.ativo())
                .build();

        return toResponseDTO(grupoRepository.save(grupo));
    }

    public GrupoResponseDTO atualizar(Long id, GrupoRequestDTO dto) {
        Grupo grupo = buscarEntidadePorId(id);

        grupo.setNome(dto.nome());
        grupo.setAtivo(dto.ativo());

        return toResponseDTO(grupoRepository.save(grupo));
    }

    public void deletar(Long id) {
        grupoRepository.delete(buscarEntidadePorId(id));
    }

    private Grupo buscarEntidadePorId(Long id) {
        return grupoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grupo não encontrado com id: " + id));
    }

    private GrupoResponseDTO toResponseDTO(Grupo grupo) {
        return new GrupoResponseDTO(
                grupo.getId(),
                grupo.getNome(),
                grupo.getAtivo(),
                grupo.getDataCriacao()
        );
    }

}
