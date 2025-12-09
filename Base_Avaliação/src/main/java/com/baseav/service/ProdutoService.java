package com.baseav.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baseav.entity.Produto;
import com.baseav.repository.ProdutoRepository;


@Service
public class ProdutoService {
	@Autowired
	private final ProdutoRepository produtoRepository;

	public ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	public List<Produto>buscaTodosProdutos(){
		return produtoRepository.findAll();
		
	}
	public Produto buscaProdutoId(Long id) {
		Optional<Produto>Produto = produtoRepository.findById(id);
		return Produto.orElse(null);
	}
	public Produto salvaProduto(Produto produto){
		return produtoRepository.save(produto);
	}
	public Produto alterarProduto(Long id, Produto alterarP) {
		Optional<Produto>existeProduto = produtoRepository.findById(id);
		if(existeProduto.isPresent()) {
			alterarP.setId(id);
			return produtoRepository.save(alterarP);
		}
		return null;
	}
	public boolean apagarProduto(Long id) {
		Optional<Produto>existeProduto= produtoRepository.findById(id);
		if(existeProduto.isPresent()) {
			produtoRepository.deleteById(id);
			return true;
		}
		return false;
	}
	public List<Produto>buscarProdutoPorNome(String nome){
		return produtoRepository.findByNome(nome);
	}
	public List<Produto>buscarProdutoPorDescricao(String descricao){
		return produtoRepository.findByDescricao(descricao);
	}
	public List<Produto>buscarProdutoPorPreco(double preco){
		return produtoRepository.findByPreco(preco);
	}
}



