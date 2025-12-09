package com.ferramentas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ferramentas.entity.Produto;
import com.ferramentas.service.ProdutoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
	private final ProdutoService produtoService;

	@Autowired
	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscaProdutosControlId(@PathVariable Long id) {
		Produto produtos = produtoService.getProdutoById(id);
		if (produtos != null) {
			return ResponseEntity.ok(produtos);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Produto>> buscaTodosProdutosControl() {
		List<Produto> Produtos = produtoService.getAllProduto();
		return ResponseEntity.ok(Produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Produto> salvaProdutosControl(@RequestBody @Valid Produto produto) {
		Produto salvaProdutos = produtoService.salvarProduto(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaProdutos);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produto> alteraProdutosControl(@PathVariable Long id, @RequestBody Produto produto) {
		Produto updateProdutos = produtoService.updateProduto(id, produto);
		if (updateProdutos != null) {
			return ResponseEntity.ok(produto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Produto> apagaProdutosControl(@PathVariable Long id) {
		boolean apagar = produtoService.deleteProduto(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}

