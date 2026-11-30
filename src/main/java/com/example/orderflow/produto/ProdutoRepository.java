package com.example.orderflow.produto;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	boolean existsBySku(String sku);
}
