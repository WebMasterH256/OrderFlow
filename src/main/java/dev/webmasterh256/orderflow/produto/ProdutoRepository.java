package dev.webmasterh256.orderflow.produto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	boolean existsBySku(String sku);
	
	Optional<Produto> findBySku(String sku);
}
