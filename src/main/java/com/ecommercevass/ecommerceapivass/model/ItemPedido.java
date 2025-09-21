package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
public class ItemPedido {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private int quantidade;
    private BigDecimal valorUnitario;

    @OneToMany
    private List<Pedido> itensPedidos;

}
