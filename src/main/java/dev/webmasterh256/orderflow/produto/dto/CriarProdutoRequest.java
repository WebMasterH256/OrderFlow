package dev.webmasterh256.orderflow.produto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CriarProdutoRequest(
	 @NotBlank @Size(max = 40) String sku,
	 @NotBlank @Size(max = 120) String nome,
	 @Positive long precoCentavos,
	 
	 @NotNull Boolean ativo
) {}
