package dev.webmasterh256.orderflow.pedido.dto;

import jakarta.validation.constraints.Positive;

public record AlterarQuantidadeItemRequest(
		@Positive int quantidade
) {}