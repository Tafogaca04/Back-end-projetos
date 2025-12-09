package com.baseav.controller;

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

import com.baseav.entity.Produto;
import com.baseav.service.ProdutoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
@Tag(name = "Modulo Lista de Produto", description = "API DE CONTROLE DE PRODUTO")
public class ProdutoController {

	@Autowired
	private final ProdutoService produtoService;

	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;

	}

	@Operation(summary = "Localizar Produto por ID")
	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscaProdutoControlId(@PathVariable Long id) {
		Produto produto = produtoService.buscaProdutoId(id);
		if (produto != null) {
			return ResponseEntity.ok(produto);
		}

		else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation(summary = "Localizar  todos os Produtos")
	@GetMapping("/")
	public ResponseEntity<List<Produto>> buscaTodosProdutoControl() {
		List<Produto> Produto = produtoService.buscaTodosProdutos();
		return ResponseEntity.ok(Produto);
	}

	@Operation(summary = "Postar Produtos")
	@PostMapping("/")
	public ResponseEntity<Produto> salvaProdutoControl(@RequestBody @Valid Produto produto) {
		Produto salvaProduto = produtoService.salvaProduto(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaProduto);
	}

	@Operation(summary = "Alterar Produto")
	@PutMapping("/{id}")
	public ResponseEntity<Produto> alteraProdutosControl(@PathVariable Long id, @RequestBody @Valid Produto produto) {
		Produto alteraProduto = produtoService.alterarProduto(id, produto);
		if (alteraProduto != null) {
			return ResponseEntity.ok(produto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation(summary = "Deletar Produto")
	@DeleteMapping("/{id}")
	public ResponseEntity<Produto> apagarProdutoControl(@PathVariable Long id) {
		boolean apagar = produtoService.apagarProduto(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation(summary = "Localizar Produto por nome")
	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Produto>> buscarProdutoPorNome(@PathVariable String nome) {
		List<Produto> produto = produtoService.buscarProdutoPorNome(nome);
		return ResponseEntity.ok(produto);
	}

	@Operation(summary = "Localizar Produto por descricao")
	@GetMapping("/descricao/{descricao}")
	public ResponseEntity<List<Produto>> buscarProdutoPorDescricao(@PathVariable String descricao) {
		List<Produto> produto = produtoService.buscarProdutoPorDescricao(descricao);
		return ResponseEntity.ok(produto);
	}

	@Operation(summary = "Localizar Produto por preco")
	@GetMapping("/preco/{preco}")
	public ResponseEntity<List<Produto>> buscarProdutoPorPreco(@PathVariable double preco) {
		List<Produto> produto = produtoService.buscarProdutoPorPreco(preco);
		return ResponseEntity.ok(produto);
	}
}