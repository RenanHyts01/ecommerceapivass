package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
public class Pedido {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private Date dataCadastro;
    private BigDecimal valorTotal;
    private PedidoStatus pedidostatus;

    @OneToMany
    private List<Pagamento> formaDePagamento;

}
