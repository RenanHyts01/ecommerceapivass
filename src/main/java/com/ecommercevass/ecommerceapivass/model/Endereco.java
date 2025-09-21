package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Endereco {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private long id;
    private String rua;
    private int numero;
    private String cep;
    private String complemento;
    private int telefone;
    private String bairro;
    private Date dataCadastro;
    private Date lastupdate;

    @OneToOne
    private Cliente cliente;
    @ManyToOne
    private Cidade cidade;



}


