package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Cartao {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private Date dataCriacao;
    private boolean excluido;
    private TipoCartao tipocartao; // por causa da cardinalidade

    @OneToOne
    private Cliente cliente;

}
