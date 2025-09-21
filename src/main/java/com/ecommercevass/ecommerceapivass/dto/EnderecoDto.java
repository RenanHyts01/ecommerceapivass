package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Endereco}
 */
@Value
public class EnderecoDto implements Serializable {
    long id;
    String rua;
    int numero;
    String cep;
    String complemento;
    int telefone;
    String bairro;
    Date dataCadastro;
    Date lastupdate;
    ClienteDto cliente;
    CidadeDto cidade;
}