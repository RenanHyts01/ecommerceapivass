package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Pedido;
import com.ecommercevass.ecommerceapivass.model.PedidoStatus;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * DTO for {@link Pedido}
 */
@Value
public class PedidoDto implements Serializable {
    long id;
    Date dataCadastro;
    BigDecimal valorTotal;
    PedidoStatus pedidostatus;
    List<PagamentoDto> formaDePagamento;
}