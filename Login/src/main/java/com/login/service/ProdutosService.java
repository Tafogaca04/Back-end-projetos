package com.login.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.entity.Produtos;
import com.login.repository.ProdutosRepository;


@Service
public class ProdutosService {
	private final ProdutosRepository produtosRepository;

	@Autowired
	public  ProdutosService(ProdutosRepository produtosRepository) {
		this.produtosRepository=produtosRepository;
	}
	public List<Produtos> getAllProdutos(){
		return produtosRepository.findAll();
	}
	public Produtos getProdutosById(Long id) {
		Optional<Produtos>produtos = produtosRepository.findById(id);
		return produtos.orElse(null);
	}
	public Produtos salvarProdutos(Produtos produtos) {
		return produtosRepository.save(produtos);
	}
	public  Produtos updateProdutos(Long id, Produtos updateProdutos) {
		Optional<Produtos>existingProdutos = produtosRepository.findById(id);
		if(existingProdutos.isPresent()) {
			updateProdutos.setId(id);
			return produtosRepository.save(updateProdutos);
		}
		return null;
	}
	public boolean deleteProdutos(Long id) {
		Optional<Produtos>existingProdutos= produtosRepository.findById(id);
		if(existingProdutos.isPresent()) {
			produtosRepository.deleteById(id);
			return true;
		}
		return false;
		}
	}


