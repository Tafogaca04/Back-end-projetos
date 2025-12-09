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
@Table(name="Itemvenda")
public class Itemvenda {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int quantidade;
    private double valor_unitario;
    
    @ManyToOne
    @JoinColumn(name="id_produto",nullable = false)//cria-se uma coluna para a chave estrangeira(tabela Produto)
    private Produto produto;
    
    @ManyToOne
    @JoinColumn(name="id_venda",nullable = false)//cria-se uma coluna para a chave estrangeira(tabela Venda)
    private Venda venda;
    
    }


