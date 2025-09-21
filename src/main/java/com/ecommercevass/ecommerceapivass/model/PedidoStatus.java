package com.ecommercevass.ecommerceapivass.model;

public enum PedidoStatus {
    AGUARDANDO_PAGAMENTO (1),
    SEPARANDO_ESTOQUE (2),
    ENTREGUE_TRANSPORTADORA (3),
    ENTREGUE_CLIENTE (4);
    private final int indice;


    PedidoStatus(int indice) {
        this.indice = indice;
    }

    public int getIndice() {
        return indice;
    }
}
