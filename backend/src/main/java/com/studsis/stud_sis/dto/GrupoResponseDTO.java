package com.studsis.stud_sis.dto;

import java.time.LocalDateTime;

public record GrupoResponseDTO(
        Long id,
        String nome,
        Boolean ativo,
        LocalDateTime dataCriacao
) {
}
