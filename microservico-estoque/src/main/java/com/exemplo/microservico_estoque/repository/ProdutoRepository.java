package com.exemplo.microservico_estoque.repository;

import com.exemplo.microservico_estoque.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}