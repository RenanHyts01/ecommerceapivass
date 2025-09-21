package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Pagamento {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private long id;
    private BigDecimal valorPago;
}
