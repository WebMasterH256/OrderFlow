package com.example.orderflow.pedido.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive


class ItemPedidoRequest(
	@NotBlank sku: String,
	@Positive qtd: Int
) {}