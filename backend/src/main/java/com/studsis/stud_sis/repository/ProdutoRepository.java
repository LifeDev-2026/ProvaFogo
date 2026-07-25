package com.studsis.stud_sis.repository;

import com.studsis.stud_sis.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
