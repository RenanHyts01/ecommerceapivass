package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.util.Date;
import java.util.List;

@Entity
public class Cliente extends Usuario {
    private Date dataNascimento;
    private String cpf;

    @OneToOne
    private Endereco endereco;
    @OneToOne
    private Cartao cartao;
    @OneToMany
    private List<Pedido> listaDePedidosDoCliente;
}

// O atributo fotoURL está sendo herdado.