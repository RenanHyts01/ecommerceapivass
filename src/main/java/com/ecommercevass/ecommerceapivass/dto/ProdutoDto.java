package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Produto;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * DTO for {@link Produto}
 */
@Value
public class ProdutoDto implements Serializable {
    long id;
    String nome;
    String Descricao;
    String fotoUrl;
    Date dataCadastro;
    Date lastUpdate;
    BigDecimal valorUnitario;
    List<ItemPedidoDto> produtosPedidos;
    List<CategoriaDto> listaDeCategorias;
}