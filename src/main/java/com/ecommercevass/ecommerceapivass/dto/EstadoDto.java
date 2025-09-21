package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Estado}
 */
@Value
public class EstadoDto implements Serializable {
    long id;
    String sigla;
    String nome;
    List<CidadeDto> listaCidades;
}