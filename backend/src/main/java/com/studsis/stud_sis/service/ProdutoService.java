package com.studsis.stud_sis.service;

import com.studsis.stud_sis.dto.GrupoResponseDTO;
import com.studsis.stud_sis.dto.ProdutoRequestDTO;
import com.studsis.stud_sis.dto.ProdutoResponseDTO;
import com.studsis.stud_sis.exception.ResourceNotFoundException;
import com.studsis.stud_sis.model.Grupo;
import com.studsis.stud_sis.model.Produto;
import com.studsis.stud_sis.repository.GrupoRepository;
import com.studsis.stud_sis.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final GrupoRepository grupoRepository;

    public ProdutoService(ProdutoRepository produtoRepository, GrupoRepository grupoRepository) {
        this.produtoRepository = produtoRepository;
        this.grupoRepository = grupoRepository;
    }

    public List<ProdutoResponseDTO> listar() {
        return produtoRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        return toResponseDTO(buscarEntidadePorId(id));
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto produto = Produto.builder()
                .nome(dto.nome())
                .descricao(dto.descricao())
                .preco_compra(dto.preco_compra())
                .quantidadeEstoque(dto.quantidadeEstoque())
                .ativo(dto.ativo())
                .grupo(buscarGrupo(dto.grupoId()))
                .natureza(dto.natureza())
                .referencia(dto.referencia())
                .codigo_EAN(dto.cod_EAN())
                .imagem(dto.imagem())
                .build();

        return toResponseDTO(produtoRepository.save(produto));
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarEntidadePorId(id);

        produto.setNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.setPreco_compra(dto.preco_compra());
        produto.setQuantidadeEstoque(dto.quantidadeEstoque());
        produto.setAtivo(dto.ativo());
        produto.setGrupo(buscarGrupo(dto.grupoId()));
        produto.setNatureza(dto.natureza());
        produto.setReferencia(dto.referencia());
        produto.setCodigo_EAN(dto.cod_EAN());
        produto.setImagem(dto.imagem());

        return toResponseDTO(produtoRepository.save(produto));
    }

    public void deletar(Long id) {
        produtoRepository.delete(buscarEntidadePorId(id));
    }

    private Produto buscarEntidadePorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com id: " + id));
    }

    private Grupo buscarGrupo(Long grupoId) {
        if (grupoId == null) {
            return null;
        }

        return grupoRepository.findById(grupoId)
                .orElseThrow(() -> new ResourceNotFoundException("Grupo não encontrado com id: " + grupoId));
    }

    private ProdutoResponseDTO toResponseDTO(Produto produto) {
        Grupo grupo = produto.getGrupo();
        GrupoResponseDTO grupoDTO = grupo == null
                ? null
                : new GrupoResponseDTO(grupo.getId(), grupo.getNome(), grupo.getAtivo(),grupo.getDataCriacao());

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco_compra(),
                produto.getQuantidadeEstoque(),
                produto.getAtivo(),
                grupoDTO,
                produto.getDataCadastroProduto(),
                produto.getNatureza(),
                produto.getReferencia(),
                produto.getCodigo_EAN(),
                produto.getImagem()
        );
    }
}
