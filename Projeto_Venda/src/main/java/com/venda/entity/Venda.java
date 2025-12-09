package com.venda.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="venda")
public class Venda {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; //atributos (colunas da tabelas)
	private String  data_venda; //atributos (colunas da tabelas)
	@ManyToOne //1:n
	@JoinColumn(name="id_cliente",nullable = false)//cria-se a coluna da chave estrangeira(da tabela Cliente)
	private Cliente cliente;// classe chamda Cliente e tabela cliente
	}