package com.studsis.stud_sis.dto;

import com.studsis.stud_sis.model.NaturezaProduto;
import com.studsis.stud_sis.enums.UnidadeMedida;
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
        NaturezaProduto natureza,
        UnidadeMedida unidadeMedida
) {
}
