package com.exemplo.microservico_pedidos.dto;

public class PedidoRequest {

    private Long produtoId;
    private Integer quantidadePedida;

    public PedidoRequest() {
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidadePedida() {
        return quantidadePedida;
    }

    public void setQuantidadePedida(Integer quantidadePedida) {
        this.quantidadePedida = quantidadePedida;
    }
}