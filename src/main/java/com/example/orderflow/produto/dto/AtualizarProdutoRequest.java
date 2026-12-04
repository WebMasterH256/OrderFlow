package com.example.orderflow.produto.dto;

public record AtualizarProdutoRequest(
	String nome,
	long precoCentavos
) {}
