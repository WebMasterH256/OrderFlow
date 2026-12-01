package com.example.orderflow.produto.dto;

public record ProdutoResponse(
	 Long id,
	 String sku,
	 String nome,
	 long precoCentavos,
	 boolean ativo
) {}
