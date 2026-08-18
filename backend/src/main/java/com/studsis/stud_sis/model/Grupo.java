package com.studsis.stud_sis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;

@Entity
@Table(name = "grupo", schema = "sch_empresa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder //Cria o padrão Builder, permitindo construir o objeto de uma maneira mais legível:
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;


    // @Column da o nome da coluna no banco, nulllabe não aceita false
    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    //O updatable = false significa que depois que o grupo for criado, a data de criação não deve ser alterada.
    @Column(name = "data_criacao", nullable = false, updatable = false )
    private LocalDateTime dataCriacao;

    @PrePersist// Antes de essa entidade ser persistida no banco, execute esse metodo. Assim não será necessário informar LocalDateTime.now na criação do grupo
    public void prePersist() {
        dataCriacao = LocalDateTime.now();
    }

}
