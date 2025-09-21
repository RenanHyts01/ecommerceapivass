package com.ecommercevass.ecommerceapivass.model;


public enum TipoCartao {
    DEBITO(1),
    CREDITO(2);
    private final int indice;


    TipoCartao(int valor) {
        this.indice = valor;
    }

    public int getValor() {
        return indice;
    }
}
