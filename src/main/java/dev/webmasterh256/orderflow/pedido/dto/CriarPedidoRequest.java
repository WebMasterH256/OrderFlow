package dev.webmasterh256.orderflow.pedido.dto;

import dev.webmasterh256.orderflow.produto.Produto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.Map;

public record CriarPedidoRequest(
	 @NotEmpty @Valid Map<Produto, Integer> produtos
) {}
