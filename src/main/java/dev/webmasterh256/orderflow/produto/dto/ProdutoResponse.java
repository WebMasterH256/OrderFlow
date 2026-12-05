package dev.webmasterh256.orderflow.produto.dto;

import dev.webmasterh256.orderflow.produto.Produto;

public record ProdutoResponse(
	 Long id,
	 String sku,
	 String nome,
	 long precoCentavos,
	 boolean ativo
) {
	public static ProdutoResponse of(Produto prod) {
		return new ProdutoResponse(
			 prod.getId(), prod.getSku(),
			 prod.getNome(), prod.getPrecoCentavos(), prod.isAtivo()
		);
	}
}
