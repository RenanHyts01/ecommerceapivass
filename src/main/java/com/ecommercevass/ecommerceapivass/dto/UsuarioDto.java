package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Usuario}
 */
@Value
public class UsuarioDto implements Serializable {
    long id;
    String nomeCompleto;
    String email;
    String senha;
    Date dataUpdate;
    Date dataCadastrado;
    String fotoUrl;
}