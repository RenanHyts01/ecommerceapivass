package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Pagamento}
 */
@Value
public class PagamentoDto implements Serializable {
    long id;
    BigDecimal valorPago;
}