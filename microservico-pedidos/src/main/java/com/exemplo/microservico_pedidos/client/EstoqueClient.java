package com.exemplo.microservico_pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "estoque-client", url = "${estoque.service.url}")
public interface EstoqueClient {

    @GetMapping("/produtos/{id}")
    ProdutoDTO obterProdutoPorId(@PathVariable("id") Long id);
}