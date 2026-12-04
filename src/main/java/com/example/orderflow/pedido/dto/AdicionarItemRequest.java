package com.example.orderflow.pedido.dto;

import jakarta.validation.constraints.Positive;

public record AdicionarItemRequest(
		@Positive long produtoId,
		@Positive int quantidade
) {}