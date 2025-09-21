package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
public class Produto {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private long id;
    private String nome;
    private String Descricao;
    private String fotoUrl;
    private Date dataCadastro;
    private Date lastUpdate;
    private BigDecimal valorUnitario;

    @OneToMany
    private List<ItemPedido> produtosPedidos;

    @ManyToMany
    private List<Categoria> listaDeCategorias;







}
