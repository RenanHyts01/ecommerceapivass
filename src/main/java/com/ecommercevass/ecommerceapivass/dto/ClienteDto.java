package com.ecommercevass.ecommerceapivass.dto;

import com.ecommercevass.ecommerceapivass.model.Endereco;
import com.ecommercevass.ecommerceapivass.model.Pedido;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.Cliente}
 */
@Value
public class ClienteDto implements Serializable {
    long id;
    String nomeCompleto;
    String email;
    String senha;
    Date dataUpdate;
    Date dataCadastrado;
    String fotoUrl;
    Date dataNascimento;
    String cpf;
    Endereco endereco;
    CartaoDto cartao;
    List<Pedido> listaDePedidosDoCliente;
}