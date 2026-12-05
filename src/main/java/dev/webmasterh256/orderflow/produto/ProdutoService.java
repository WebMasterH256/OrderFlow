package dev.webmasterh256.orderflow.produto;

import dev.webmasterh256.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import dev.webmasterh256.orderflow.compartilhado.erro.RegraDeNegocioException;
import dev.webmasterh256.orderflow.produto.dto.CriarProdutoRequest;
import dev.webmasterh256.orderflow.produto.dto.ProdutoResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {
	
	@Autowired
	private final ProdutoRepository prodRepos;
	
	public ProdutoService(ProdutoRepository prodRepos) {
		this.prodRepos = prodRepos;
	}
	private static final String 
		 PRODUTO_NAO_ENCONTRADO = "O produto requerido não foi encontrado";
	
	private Produto buscarPorSku(String sku) {
		return prodRepos
				.findBySku(sku)
				.orElseThrow(() -> new RecursoNaoEncontradoException(PRODUTO_NAO_ENCONTRADO));
	}
	
	
	public ProdutoResponse getBySku(String sku) {
		return ProdutoResponse.of(buscarPorSku(sku));
	}
	
	@Transactional(readOnly = true)
	public Page<ProdutoResponse> listar(Pageable pageable) {
		return prodRepos.findAll(pageable)
			        .map(ProdutoResponse::of);
	}
	
	@Transactional
	public ProdutoResponse criarProduto(CriarProdutoRequest req)
	{
		if (prodRepos.existsBySku(req.sku())) {
			throw new RegraDeNegocioException("Produto ja existe");
		}
		
		return ProdutoResponse.of(
			 prodRepos.save(
					new Produto(req.sku(), req.nome(), req.precoCentavos(), req.ativo())
			 )
		);
	}
	
	
	@Transactional
	public void definirAtivo(String sku, boolean ativo) {
		var prod = buscarPorSku(sku);
		if (ativo) prod.ativar(); else prod.desativar();
		prodRepos.save(prod);
	}
	
	@Transactional
	public void atualizarBySku(String sku, String novoNome, long precoCentavos) {
		
		var prod = this.buscarPorSku(sku);
		
		prod.atualizarNome(novoNome);
		prod.atualizarPreco(precoCentavos);
		prodRepos.save(prod);
	}
	
}
