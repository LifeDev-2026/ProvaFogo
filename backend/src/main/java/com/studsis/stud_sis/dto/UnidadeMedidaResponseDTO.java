package com.studsis.stud_sis.dto;

public record UnidadeMedidaResponseDTO(

        Long id,
        String descricao,
        String sigla,
        String observacao,
        Boolean ativo
) {
}
