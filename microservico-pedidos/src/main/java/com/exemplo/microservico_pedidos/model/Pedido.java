package com.exemplo.microservico_pedidos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // referencia logica ao produto que vive no Microservico A
    private Long produtoId;

    private Integer quantidadePedida;

    // "APROVADO", "REJEITADO" ou "INDISPONIVEL"
    private String status;

    public Pedido() {
    }

    public Pedido(Long produtoId, Integer quantidadePedida, String status) {
        this.produtoId = produtoId;
        this.quantidadePedida = quantidadePedida;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}