package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Endereco;
import lombok.Value;

import java.io.Serializable;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Cidade}
 */
@Value
public class CidadeDto implements Serializable {
    long id;
    String nome;
    List<Endereco> listaEnderecos;
}