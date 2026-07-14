package com.exemplo.microservico_pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// A anotacao indica que o Spring deve gerar a implementacao deste cliente
// HTTP automaticamente
@FeignClient(name = "estoque-client", url = "${estoque.service.url}")
public interface EstoqueClient {

    // Mapeia o endpoint exato do Microservico A que retorna o produto
    @GetMapping("/produtos/{id}")
    ProdutoDTO obterProdutoPorId(@PathVariable("id") Long id);
}