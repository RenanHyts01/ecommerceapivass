package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Cidade {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;

    @OneToMany
    private List<Endereco> listaEnderecos;


}
