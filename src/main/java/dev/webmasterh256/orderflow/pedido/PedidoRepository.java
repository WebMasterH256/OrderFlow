package dev.webmasterh256.orderflow.pedido;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PedidoRepository extends JpaRepository<Pedido, UUID> {

	@EntityGraph(attributePaths = {"itens", "itens.produto"})
	Optional<Pedido> findWithItemsById(UUID id);
}
