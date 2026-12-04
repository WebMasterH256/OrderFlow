package com.example.orderflow.pedido;

import com.example.orderflow.pedido.dto.PedidoResponse;
import com.example.orderflow.pedido.dto.AdicionarItemRequest;
import com.example.orderflow.pedido.dto.AlterarQuantidadeItemRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	
	@Autowired
	private final PedidoService pedidoService;

	public PedidoController(PedidoService pedidoService) {
		this.pedidoService = pedidoService;
	}
	
	
	@GetMapping("/{id}")
	public PedidoResponse getPedido(@PathVariable UUID id) {
		return pedidoService.getById(id);
	}
	
	@GetMapping
	public List<PedidoResponse> getPedidos() {
		return pedidoService.getAll();
	}
	
	// PedidoController.java
	@PostMapping("/{id}/cancelamento")
	@ResponseStatus(HttpStatus.CREATED)
	public PedidoResponse cancelar(@PathVariable UUID id) {
		return pedidoService.cancelar(id);
	}
	
	@PostMapping("/{id}/itens")
	@ResponseStatus(HttpStatus.CREATED)
	public void adicionarItem(@PathVariable UUID id, @Valid @RequestBody AdicionarItemRequest request) {
		pedidoService.adicionarItem(id, request.produtoId(), request.quantidade());
	}
	
	@PatchMapping("/{id}/itens/{itemId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void alterarQuantidadeItem(@PathVariable UUID id, @PathVariable Long itemId,
	                                  @Valid @RequestBody AlterarQuantidadeItemRequest request) {
		pedidoService.alterarQuantidadeItem(id, itemId, request.quantidade());
	}

	@DeleteMapping("/{id}/itens/{itemId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void removerItem(@PathVariable UUID id, @PathVariable Long itemId) {
		pedidoService.removerItem(id, itemId);
	}
	
}
