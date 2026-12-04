package com.example.orderflow.pedido.dto;

import com.example.orderflow.pedido.ItemPedido;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CriarPedidoRequest(
	 @NotEmpty List<ItemPedido> produtos
) {}
