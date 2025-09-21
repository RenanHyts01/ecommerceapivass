package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Pedido;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.ItemPedido}
 */
@Value
public class ItemPedidoDto implements Serializable {
    long id;
    int quantidade;
    BigDecimal valorUnitario;
    List<Pedido> itensPedidos;
}