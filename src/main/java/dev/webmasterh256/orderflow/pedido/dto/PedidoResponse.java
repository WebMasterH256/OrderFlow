package dev.webmasterh256.orderflow.pedido.dto;

import dev.webmasterh256.orderflow.pedido.Pedido;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record PedidoResponse(
	 UUID id,
	 long totalCentavos,
	 OffsetDateTime dataCriacao,
	 List<ItemPedidoResponse> itens
) {
	public static PedidoResponse of(Pedido pedido) {
		return new PedidoResponse(
			 pedido.getId(), pedido.getTotalCentavos(),
			 pedido.getDataCriacao(), pedido.getItens().stream().map(ItemPedidoResponse::of).toList()
		);
	}
}
