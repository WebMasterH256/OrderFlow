package com.example.orderflow.produto;

import com.example.orderflow.produto.dto.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController 
{
	@Autowired
	private final ProdutoService prodService;
	
	public ProdutoController(ProdutoService prodService) {
		this.prodService = prodService;
	}
	
	
	
	@GetMapping("/{sku}")
	public ProdutoResponse getBySku(@PathVariable String sku) {
		return prodService.getBySku(sku);
	}
	
	@GetMapping
	public List<ProdutoResponse> getAll() {
		return prodService.getAll();
	}
	
	@GetMapping("/lista")
	public Page<ProdutoResponse> listarProdutos(Pageable page) {
		return prodService.listar(page);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProdutoResponse criarProduto (@Valid @RequestBody CriarProdutoRequest req)
	{
		var prod = prodService.criarProduto(req);
		return ProdutoResponse.of(prod);
	}
	
	
	@PutMapping("/{sku}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void atualizarBySku (@PathVariable String sku, @Valid @RequestBody AtualizarProdutoRequest req) {
		prodService.atualizarBySku(sku, req.nome(), req.precoCentavos());
	}
	
	@PutMapping("/{sku}/status")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void trocarStatus (@PathVariable String sku) {
		prodService.atualizarStatus(sku);
	}
	
}
