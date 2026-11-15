package com.studsis.stud_sis.dto;

import com.studsis.stud_sis.model.UnidadeMedida;
import com.studsis.stud_sis.model.NaturezaProduto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProdutoRequestDTO(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        String descricao,

        @NotNull(message = "Preço é obrigatório")
        @Positive(message = "Preço deve ser maior que zero")
        BigDecimal preco_compra,

        @NotNull(message = "Quantidade em estoque é obrigatória")
        @PositiveOrZero(message = "Quantidade em estoque não pode ser negativa")
        Integer quantidadeEstoque,

        @NotNull(message = "Informe se o produto está ativo")
        Boolean ativo,

        Long grupoId,
        NaturezaProduto natureza,

        @NotNull(message = "Unidade de medida é obrigatoria")
        Long unidadeMedida,
        String referencia,
        String cod_EAN,
        String imagem

) {
}
