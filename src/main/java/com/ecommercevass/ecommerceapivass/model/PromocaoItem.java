package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
public class PromocaoItem {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    private BigDecimal valorPromocao;
    private Date dataCadastro;
    private Date lastUpdate;

    @ManyToOne
    private Produto produto;



}
