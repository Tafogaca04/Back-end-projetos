package com.venda.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor//não há argumentos no método construtor
@AllArgsConstructor//gera um construtor que inicialize todos os (argumentos)na classe
@Entity
@Table(name="produto")
public class Produto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;// esta chave primária será estrangeira na tabela Itemvenda 
	private String descricao;
	private String nome;
	private double preco;
}
