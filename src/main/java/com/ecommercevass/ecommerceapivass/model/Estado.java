package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Estado {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private String sigla;
    private String nome;

    @OneToMany
    private List<Cidade> listaCidades;


}
