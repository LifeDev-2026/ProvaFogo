package com.studsis.stud_sis.model;

import com.studsis.stud_sis.model.UnidadeMedida;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "produto", schema = "sch_empresa")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "descricao", length = 500)
    private String descricao;

    @Column(name = "preco_compra", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco_compra;

    @Column(name = "quantidade_estoque", nullable = false)
    private Integer quantidadeEstoque;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grupo_id", nullable = true)
    private Grupo grupo;

    @CreationTimestamp
    @Column(name = "data_cadastro_produto", nullable = false)
    private LocalDateTime dataCadastroProduto;

    @Enumerated(EnumType.STRING)
    @Column(name = "natureza", nullable = false)
    private NaturezaProduto natureza;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unidade_medida_id", nullable = false)
    private UnidadeMedida unidadeMedida;

    @Column(name = "referencia", nullable = false)
    private String referencia;

    @Column(name = "codigo_EAN", nullable = false)
    private String codigo_EAN;

    @Column(name = "imagem", nullable = false)
    private String  imagem;



}
