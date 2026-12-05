package dev.webmasterh256.orderflow.pedido;

import dev.webmasterh256.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import dev.webmasterh256.orderflow.compartilhado.erro.RegraDeNegocioException;
import dev.webmasterh256.orderflow.pedido.dto.ItemPedidoResponse;
import dev.webmasterh256.orderflow.produto.Produto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PedidoItensTest {

	@Test
	void adicionaAlteraQuantidadeERemoveItemAtualizandoTotal() {
		var pedido = Pedido.criar();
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
	void respostaDoItemUsaSkuENomeDoProdutoAssociado() {
		var pedido = Pedido.criar();
		var produto = new Produto("SKU-1", "Produto", 500, true);
		pedido.adicionarItem(produto, 2);

		var response = ItemPedidoResponse.of(pedido.getItens().getFirst());

		assertEquals("SKU-1", response.sku());
		assertEquals("Produto", response.nome());
		assertEquals(2, response.quantidade());
		assertEquals(500, response.precoUnitarioCentavos());
		assertEquals(1_000, response.subtotalCentavos());
	}

	@Test
	void rejeitaQuantidadeInvalidaSemAlterarPedido() {
		var pedido = Pedido.criar();
		var produto = new Produto("SKU-1", "Produto", 500, true);
		pedido.adicionarItem(produto, 2);
		var item = pedido.getItens().getFirst();

		assertThrows(RegraDeNegocioException.class, () -> pedido.alterarQuantidadeItem(item, 0));
		assertEquals(2, item.getQuantidade());
		assertEquals(1_000, pedido.getTotalCentavos());
		assertThrows(RegraDeNegocioException.class, () -> pedido.adicionarItem(produto, -1));
	}

	@Test
	void rejeitaProdutoInativoSemAlterarPedido() {
		var pedido = Pedido.criar();
		var produto = new Produto("SKU-1", "Produto", 500, false);

		assertThrows(RegraDeNegocioException.class, () -> pedido.adicionarItem(produto, 1));
		assertEquals(0, pedido.getItens().size());
		assertEquals(0, pedido.getTotalCentavos());
	}

	@Test
	void naoPermiteAlterarItensDePedidoEnviado() {
		var pedido = Pedido.criar();
		var produto = new Produto("SKU-1", "Produto", 500, true);
		pedido.adicionarItem(produto, 2);
		var item = pedido.getItens().getFirst();
		pedido.mudarStatus(StatusPedido.RESERVADO);
		pedido.mudarStatus(StatusPedido.PAGO);
		pedido.mudarStatus(StatusPedido.ENVIADO);

		assertThrows(RegraDeNegocioException.class, () -> pedido.adicionarItem(produto, 1));
		assertThrows(RegraDeNegocioException.class, () -> pedido.alterarQuantidadeItem(item, 3));
		assertThrows(RegraDeNegocioException.class, () -> pedido.removerItem(item));
		assertEquals(1, pedido.getItens().size());
		assertEquals(2, item.getQuantidade());
		assertEquals(1_000, pedido.getTotalCentavos());
	}

	@Test
	void naoAlteraNemRemoveItemDeOutroPedido() {
		var primeiroPedido = Pedido.criar();
		var segundoPedido = Pedido.criar();
		primeiroPedido.adicionarItem(new Produto("SKU-1", "Produto", 500, true), 1);
		var item = primeiroPedido.getItens().getFirst();

		assertThrows(RecursoNaoEncontradoException.class,
				() -> segundoPedido.alterarQuantidadeItem(item, 2));
		assertThrows(RecursoNaoEncontradoException.class, () -> segundoPedido.removerItem(item));
		assertEquals(500, primeiroPedido.getTotalCentavos());
	}
}