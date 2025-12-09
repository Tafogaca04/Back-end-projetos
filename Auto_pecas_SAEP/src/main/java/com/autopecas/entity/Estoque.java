package com.autopecas.entity;
import jakarta.persistence.Column;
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

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estoque")
    private Long idEstoque;

    @Column(name = "localizacao")
    private String localizacao;

    @Column(name = "quantidade")
    private Integer quantidade;

    // Relacionamento: Muitos Estoques para Um Produto
    // Esta é a dona do relacionamento e contém a chave estrangeira.
    @ManyToOne
    @JoinColumn(name = "idProduto", nullable = false) // Mapeia a coluna da chave estrangeira
    private Produto produto;
}