package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Cliente;
import com.ecommercevass.ecommerceapivass.model.TipoCartao;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Cartao}
 */
@Value
public class CartaoDto implements Serializable {
    long id;
    Date dataCriacao;
    boolean excluido;
    TipoCartao tipocartao;
    Cliente cliente;
}