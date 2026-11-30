package com.example.orderflow.produto;

import com.example.orderflow.compartilhado.erro.RegraDeNegocioException;
import com.example.orderflow.produto.dto.CriarProdutoRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {
	private final ProdutoRepository prodRepos;
	
	public ProdutoService(ProdutoRepository prodRepos) {
		this.prodRepos = prodRepos;
	}
	
	@Transactional
	public Produto criar(CriarProdutoRequest req) 
	{
		if (prodRepos.existsBySku(req.sku())) {
			throw new RegraDeNegocioException("Produto ja existe");
		}
		
		return prodRepos.save(
			 new Produto(req.sku(), req.nome(), req.precoCentavos())
		);
	}
}
