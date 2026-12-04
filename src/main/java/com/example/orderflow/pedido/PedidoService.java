package com.example.orderflow.pedido;

import com.example.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import com.example.orderflow.pedido.dto.PedidoResponse;
import com.example.orderflow.produto.Produto;
import com.example.orderflow.produto.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class PedidoService {
	
	@Autowired
	private final PedidoRepository pedidoRepos;
	private final ProdutoRepository produtoRepos;

	public PedidoService(PedidoRepository pedidoRepos, ProdutoRepository produtoRepos) {
		this.pedidoRepos = pedidoRepos;
		this.produtoRepos = produtoRepos;
	}
	
	private static final String
		 PEDIDO_NAO_ENCONTRADO = "O pedido requerido não foi encontrado";
	
	@Transactional
	@EntityGraph(attributePaths = {"itens", "itens.produto"})
	protected Pedido buscarPorId(UUID id) {
		return pedidoRepos.findWithItemsById(id)
			        .orElseThrow(() -> new RecursoNaoEncontradoException(PEDIDO_NAO_ENCONTRADO));
	}
	
	@Transactional
	public PedidoResponse getById(UUID id) {
		return PedidoResponse.of(buscarPorId(id));
	}
	
	@Transactional
	public List<PedidoResponse> getAll() {
		return pedidoRepos.findAll().stream()
			 .map(PedidoResponse::of)
			 .toList();
	}
	
	@Transactional
	public void mudarStatus(UUID id, StatusPedido novoStatus) {
		Pedido pedido = buscarPorId(id);
		pedido.mudarStatus(novoStatus);
		pedidoRepos.save(pedido);
	}
	
	@Transactional
	public void adicionarItem(UUID id, Long produtoId, int qtd) {
		Pedido pedido = buscarPorId(id);
		Produto produto = produtoRepos.findById(produtoId)
				.orElseThrow(() -> new RecursoNaoEncontradoException("O produto requerido não foi encontrado"));
		pedido.adicionarItem(produto, qtd);
		pedidoRepos.save(pedido);
	}
	
	@Transactional
	public void alterarQuantidadeItem(UUID id, Long itemId, int quantidade) {
		Pedido pedido = buscarPorId(id);
		ItemPedido item = buscarItem(pedido, itemId);
		pedido.alterarQuantidadeItem(item, quantidade);
		pedidoRepos.save(pedido);
	}

	@Transactional
	public void removerItem(UUID id, Long itemId) {
		Pedido pedido = buscarPorId(id);
		ItemPedido item = buscarItem(pedido, itemId);
		pedido.removerItem(item);
		pedidoRepos.save(pedido);
	}

	private ItemPedido buscarItem(Pedido pedido, Long itemId) {
		return pedido.getItens().stream()
				.filter(item -> Objects.equals(item.getId(), itemId))
				.findFirst()
				.orElseThrow(() -> new RecursoNaoEncontradoException("O item requerido não foi encontrado neste pedido"));
	}
	
	// PedidoService.java
	@Transactional
	public PedidoResponse cancelar(UUID id) {
		Pedido pedido = buscarPorId(id);
		pedido.cancelar();
		return PedidoResponse.of(pedido);
	}
	
}
