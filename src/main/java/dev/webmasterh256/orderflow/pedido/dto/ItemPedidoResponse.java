package dev.webmasterh256.orderflow.pedido.dto;

import dev.webmasterh256.orderflow.pedido.ItemPedido;

public record ItemPedidoResponse(
	String sku,
	String nome,
	int quantidade,
	long precoUnitarioCentavos,
	long subtotalCentavos
) {
	public static ItemPedidoResponse of(ItemPedido i) {
		var produto = i.getProduto();
		return new ItemPedidoResponse(produto.getSku(), produto.getNome(), i.getQuantidade(), i.getPrecoUnitarioCentavos(), i.subtotal());
	}
}