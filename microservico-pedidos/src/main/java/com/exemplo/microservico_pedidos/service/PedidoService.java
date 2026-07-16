package com.exemplo.microservico_pedidos.service;

import com.exemplo.microservico_pedidos.client.EstoqueClient;
import com.exemplo.microservico_pedidos.client.ProdutoDTO;
import com.exemplo.microservico_pedidos.dto.PedidoRequest;
import com.exemplo.microservico_pedidos.model.Pedido;
import com.exemplo.microservico_pedidos.repository.PedidoRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PedidoService {

    private static final String APROVADO = "APROVADO";
    private static final String REJEITADO = "REJEITADO";
    private static final String INDISPONIVEL = "INDISPONIVEL";

    private final PedidoRepository pedidoRepository;
    private final EstoqueClient estoqueClient;

    public PedidoService(PedidoRepository pedidoRepository, EstoqueClient estoqueClient) {
        this.pedidoRepository = pedidoRepository;
        this.estoqueClient = estoqueClient;
    }

    public Pedido criarPedido(PedidoRequest request) {
        String status = avaliarStatus(request);
        Pedido pedido = new Pedido(request.getProdutoId(), request.getQuantidadePedida(), status);
        return pedidoRepository.save(pedido);
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    private String avaliarStatus(PedidoRequest request) {
        try {
            ProdutoDTO produto = estoqueClient.obterProdutoPorId(request.getProdutoId());

            boolean estoqueSuficiente = produto.getQuantidadeEstoque() != null
                    && produto.getQuantidadeEstoque() >= request.getQuantidadePedida();

            return estoqueSuficiente ? APROVADO : REJEITADO;

        } catch (FeignException.NotFound e) {
            return REJEITADO;
        } catch (FeignException e) {
            return INDISPONIVEL;
        }
    }
}