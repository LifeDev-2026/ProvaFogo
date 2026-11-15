package com.studsis.stud_sis.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UnidadeMedidaRequestDTO(

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotBlank(message = "Sigla é obrigatório")
        String sigla,

        String observacao,

        @NotNull(message = "Informar se a unidade está ativa")
        Boolean ativo
) {
}
