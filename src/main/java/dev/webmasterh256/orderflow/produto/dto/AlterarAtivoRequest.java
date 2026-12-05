package dev.webmasterh256.orderflow.produto.dto;

import jakarta.validation.constraints.NotNull;

public record AlterarAtivoRequest (
	 @NotNull Boolean ativo
) {}
