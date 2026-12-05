package dev.webmasterh256.orderflow.pedido.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ItemPedidoRequest(
	@NotBlank String sku,
	@Positive int quantidade
) {}