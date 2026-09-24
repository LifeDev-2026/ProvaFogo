package com.studsis.stud_sis.enums;

import lombok.Getter;

@Getter
public enum UnidadeMedida {

    UNIDADE("Unidade", "UN"),
    LITRO("Litro", "LT"),
    PACOTE("Pacote", "PCT"),
    QUILOGRAMA("Quilograma", "KG"),
    GRAMA("Grama", "G"),
    CAIXA("Caixa", "CX"),
    METRO("Metro", "M");

    private final String descricao;
    private final String sigla;

    UnidadeMedida(String descricao, String sigla) {
        this.descricao = descricao;
        this.sigla = sigla;
    }
}
