package com.example.orderflow.produto;

import com.example.orderflow.compartilhado.erro.RecursoNaoEncontradoException;
import com.example.orderflow.compartilhado.erro.RegraDeNegocioException;
import com.example.orderflow.compartilhado.erro.TransacaoInvalidaException;
import com.example.orderflow.produto.dto.CriarProdutoRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {
	
	@Autowired
	private final ProdutoRepository prodRepos;
	
	public ProdutoService(ProdutoRepository prodRepos) {
		this.prodRepos = prodRepos;
	}
	
	public Produto getBySku(String sku) {
		return prodRepos
			        .findBySku(sku)
			        .orElseThrow(() -> new RecursoNaoEncontradoException("O produto requerido não foi encontrado"));
	}
	
	@Transactional
	public Produto criar(CriarProdutoRequest req) 
	{
		if (prodRepos.existsBySku(req.sku())) {
			throw new RegraDeNegocioException("Produto ja existe");
		}
		
		return prodRepos.save(
			 new Produto(req.sku(), req.nome(), req.precoCentavos(), req.ativo())
		);
	}
	
	@Transactional
	public void ativarBySku(String sku) {
		var prod = prodRepos
			            .findBySku(sku)
			            .orElseThrow(() -> new RecursoNaoEncontradoException("O produto requerido não foi encontrado"));
		
		prod.ativar();
		prodRepos.save(prod);
	}
	@Transactional
	public void desativarBySku(String sku) {
		var prod = prodRepos
			            .findBySku(sku)
			            .orElseThrow(() -> new RecursoNaoEncontradoException("O produto requerido não foi encontrado"));
		
		prod.desativar();
		prodRepos.save(prod);
	}
	
	@Transactional
	public void atualizarBySku(String sku, long precoCentavos) {
		
		if (precoCentavos < 0) throw new TransacaoInvalidaException("O preço não pode ser negativo");
		
		var prod = prodRepos
			            .findBySku(sku)
			            .orElseThrow(() -> new RecursoNaoEncontradoException("O produto requerido não foi encontrado"));
		prod.atualizarPreco(precoCentavos);
		prodRepos.save(prod);
	}
	
}
