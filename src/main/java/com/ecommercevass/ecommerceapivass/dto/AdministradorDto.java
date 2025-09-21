package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Categoria;
import com.ecommercevass.ecommerceapivass.model.Produto;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Administrador}
 */
@Value
public class AdministradorDto implements Serializable {
    long id;
    String nomeCompleto;
    String email;
    String senha;
    Date dataUpdate;
    Date dataCadastrado;
    String fotoUrl;
    List<Categoria> listaADMdeCategoria;
    List<Produto> listaDeProdutosCadastrados;
}