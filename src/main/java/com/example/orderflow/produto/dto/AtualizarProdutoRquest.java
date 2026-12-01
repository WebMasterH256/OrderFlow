package com.example.orderflow.produto.dto;

public record AtualizarProdutoRquest (
	String nome,
	long precoCentavos
) {}
