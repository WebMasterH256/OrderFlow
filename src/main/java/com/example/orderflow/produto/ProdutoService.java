package com.example.orderflow.produto;

import com.example.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import com.example.orderflow.compartilhado.erro.RegraDeNegocioException;
import com.example.orderflow.compartilhado.erro.TransacaoInvalidaException;
import com.example.orderflow.produto.dto.CriarProdutoRequest;
import com.example.orderflow.produto.dto.ProdutoResponse;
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
	
	
	// NUNCA USA ISSO EM PRODUÇÃO
	private Produto buscarPorSku(String sku) {
		return prodRepos
				.findBySku(sku)
				.orElseThrow(() -> new RecursoNaoEncontradoException(PRODUTO_NAO_ENCONTRADO));
	}
	
	
	public ProdutoResponse getBySku(String sku) {
		return ProdutoResponse.of(buscarPorSku(sku));
	}
	
	public List<ProdutoResponse> getAll() {
		return prodRepos.findAll().stream()
			        .map(ProdutoResponse::of)
			        .toList();
	}
	
	@Transactional(readOnly = true)
	public Page<ProdutoResponse> listar(Pageable pageable) {
		return prodRepos.findAll(pageable)
			        .map(ProdutoResponse::of);
	}
	
	@Transactional
	public Produto criarProduto(CriarProdutoRequest req) 
	{
		if (prodRepos.existsBySku(req.sku())) {
			throw new RegraDeNegocioException("Produto ja existe");
		}
		
		return prodRepos.save(
			 new Produto(req.sku(), req.nome(), req.precoCentavos(), req.ativo())
		);
	}
	
	@Transactional
	public void atualizarStatus(String sku) {
		var prod = this.buscarPorSku(sku);
	
		if (prod.isAtivo())
			prod.desativar();
		else
			prod.ativar();
		
		prodRepos.save(prod);
	}
	
	@Transactional
	public void atualizarBySku(String sku, String novoNome, long precoCentavos) {
		
		if (precoCentavos <= 0) throw new TransacaoInvalidaException("O preço não pode ser negativo");
		
		var prod = this.buscarPorSku(sku);
		
		prod.atualizarNome(novoNome);
		prod.atualizarPreco(precoCentavos);
		prodRepos.save(prod);
	}
	
}
