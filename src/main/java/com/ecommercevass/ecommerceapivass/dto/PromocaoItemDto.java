package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.PromocaoItem}
 */
@Value
public class PromocaoItemDto implements Serializable {
    long id;
    BigDecimal valorPromocao;
    Date dataCadastro;
    Date lastUpdate;
    ProdutoDto produto;
}