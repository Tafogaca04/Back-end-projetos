package com.baseav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baseav.entity.Produto;

public interface ProdutoRepository  extends JpaRepository<Produto, Long>{
	List<Produto>findByNome( String nome);
	List<Produto>findByDescricao(String descricao);
	List <Produto>findByPreco(double preco);

}
