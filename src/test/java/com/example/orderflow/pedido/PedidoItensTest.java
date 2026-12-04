package com.example.orderflow.pedido;

import com.example.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import com.example.orderflow.compartilhado.erro.RegraDeNegocioException;
import com.example.orderflow.produto.Produto;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PedidoItensTest {

	@Test
	void adicionaAlteraQuantidadeERemoveItemAtualizandoTotal() {
		var pedido = new Pedido(new ArrayList<>());
		var produto = new Produto("SKU-1", "Produto", 500, true);

		pedido.adicionarItem(produto, 2);
		var item = pedido.getItens().getFirst();

		assertEquals(1_000, pedido.getTotalCentavos());

		pedido.alterarQuantidadeItem(item, 3);
		assertEquals(3, item.getQuantidade());
		assertEquals(1_500, pedido.getTotalCentavos());

		pedido.removerItem(item);
		assertEquals(0, pedido.getTotalCentavos());
		assertEquals(0, pedido.getItens().size());
	}

	@Test
	void rejeitaQuantidadeInvalidaSemAlterarPedido() {
		var pedido = new Pedido(new ArrayList<>());
		var produto = new Produto("SKU-1", "Produto", 500, true);
		pedido.adicionarItem(produto, 2);
		var item = pedido.getItens().getFirst();

		assertThrows(RegraDeNegocioException.class, () -> pedido.alterarQuantidadeItem(item, 0));
		assertEquals(2, item.getQuantidade());
		assertEquals(1_000, pedido.getTotalCentavos());
		assertThrows(RegraDeNegocioException.class, () -> pedido.adicionarItem(produto, -1));
	}

	@Test
	void naoAlteraNemRemoveItemDeOutroPedido() {
		var primeiroPedido = new Pedido(new ArrayList<>());
		var segundoPedido = new Pedido(new ArrayList<>());
		primeiroPedido.adicionarItem(new Produto("SKU-1", "Produto", 500, true), 1);
		var item = primeiroPedido.getItens().getFirst();

		assertThrows(RecursoNaoEncontradoException.class,
				() -> segundoPedido.alterarQuantidadeItem(item, 2));
		assertThrows(RecursoNaoEncontradoException.class, () -> segundoPedido.removerItem(item));
		assertEquals(500, primeiroPedido.getTotalCentavos());
	}
}