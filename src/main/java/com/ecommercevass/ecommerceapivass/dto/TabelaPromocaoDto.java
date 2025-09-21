package com.ecommercevass.ecommerceapivass.dto;

import lombok.Value;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * DTO for {@link com.ecommercevass.ecommerceapivass.model.TabelaPromocao}
 */
@Value
public class TabelaPromocaoDto implements Serializable {
    long id;
    String nome;
    String descricao;
    Date dataInicio;
    Date dataFim;
    Date dataCadastro;
    Date lastUpdate;
    List<PromocaoItemDto> listaDeItensDePromocao;
}