package com.studsis.stud_sis.dto;

import com.studsis.stud_sis.model.NaturezaProduto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        String descricao,
        BigDecimal preco,
        Integer quantidadeEstoque,
        Boolean ativo,
        GrupoResponseDTO grupo,
        LocalDateTime dataCadastroProduto,
        NaturezaProduto natureza
) {
}
