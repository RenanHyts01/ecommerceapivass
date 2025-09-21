package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Categoria {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private String image;
    private String nome;
    private String descricao;

    @ManyToMany
    private List<Produto> listaDeProdutos;



}
