package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Produto;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Categoria}
 */
@Value
public class CategoriaDto implements Serializable {
    long id;
    String image;
    String nome;
    String descricao;
    List<Produto> listaDeProdutos;
}