package com.example.orderflow.pedido.dto;

import com.example.orderflow.pedido.ItemPedido;
import com.example.orderflow.pedido.Pedido;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record PedidoResponse(
	 UUID id,
	 long totalCentavos,
	 OffsetDateTime dataCriacao,
	 List<ItemPedido> itens
) {
	public static PedidoResponse of(Pedido pedido) {
		return new PedidoResponse(
			 pedido.getId(), pedido.getTotalCentavos(),
			 pedido.getDataCriacao(), pedido.getItens()
		);
	}
}
