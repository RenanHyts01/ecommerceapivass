package com.ecommercevass.ecommerceapivass.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.util.List;

@Entity
public class Administrador extends Usuario {

    @ManyToOne
    private List<Categoria> listaADMdeCategoria;

    @ManyToOne
    private List<Produto> listaDeProdutosCadastrados;

}
