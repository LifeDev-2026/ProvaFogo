package com.studsis.stud_sis.service;

import com.studsis.stud_sis.dto.UnidadeMedidaRequestDTO;
import com.studsis.stud_sis.dto.UnidadeMedidaResponseDTO;
import com.studsis.stud_sis.exception.ResourceNotFoundException;
import com.studsis.stud_sis.model.UnidadeMedida;
import com.studsis.stud_sis.repository.GrupoRepository;
import com.studsis.stud_sis.repository.ProdutoRepository;
import com.studsis.stud_sis.repository.UnidadeMedidaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnidadeMedidaService {

    private final UnidadeMedidaRepository unidadeMedidaRepository;
    private final ProdutoRepository produtoRepository;
    private final GrupoRepository grupoRepository;

    public UnidadeMedidaService(UnidadeMedidaRepository unidadeMedidaRepository,ProdutoRepository produtoRepository, GrupoRepository grupoRepository){
        this.unidadeMedidaRepository= unidadeMedidaRepository;
        this.produtoRepository= produtoRepository;
        this.grupoRepository = grupoRepository;
    }


public List<UnidadeMedidaResponseDTO> listar(){
    return unidadeMedidaRepository.findAll()
            .stream()
            .map(this::toResponseDTO)
            .toList();
}

public UnidadeMedidaResponseDTO buscarPorId(Long id){
    return toResponseDTO(buscarEntidadePorId(id));
}

public UnidadeMedidaResponseDTO criar(UnidadeMedidaRequestDTO dto){
    UnidadeMedida unidadeMedida= UnidadeMedida.builder()// construtor personalizado
            .descricao(dto.descricao())
            .sigla(dto.sigla())
            .observacao(dto.observacao())
            .ativo(dto.ativo())
            .build(); // entrega o objeto pronto

    return toResponseDTO(unidadeMedidaRepository.save(unidadeMedida));

}

public UnidadeMedidaResponseDTO atualizar (Long id, UnidadeMedidaRequestDTO dto){
    UnidadeMedida unidadeMedida= buscarEntidadePorId(id);

    unidadeMedida.setDescricao(dto.descricao());
    unidadeMedida.setSigla(dto.sigla());
    unidadeMedida.setObservacao(dto.observacao());
    unidadeMedida.setAtivo(dto.ativo());

    return toResponseDTO(unidadeMedidaRepository.save(unidadeMedida));
}

public void deletar(Long id){
    unidadeMedidaRepository.delete(buscarEntidadePorId(id));
}

private UnidadeMedida buscarEntidadePorId(Long id){
        return unidadeMedidaRepository.findById(id)
            .orElseThrow(()->new ResourceNotFoundException("Unidade de Medida não encontrada com id" + id));
}
// nao criei o metodo de buscar grupo por id

public UnidadeMedidaResponseDTO toResponseDTO(UnidadeMedida unidadeMedida){
    return  new UnidadeMedidaResponseDTO(
            unidadeMedida.getId(),
            unidadeMedida.getDescricao(),
            unidadeMedida.getSigla(),
            unidadeMedida.getObservacao(),
            unidadeMedida.getAtivo());
}}