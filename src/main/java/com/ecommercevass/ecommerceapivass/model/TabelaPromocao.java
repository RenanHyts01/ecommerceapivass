package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class TabelaPromocao {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String descricao;
    private Date dataInicio;
    private Date dataFim;
    private Date dataCadastro;
    private Date lastUpdate;

    @OneToMany
    private List<PromocaoItem> listaDeItensDePromocao;


}
