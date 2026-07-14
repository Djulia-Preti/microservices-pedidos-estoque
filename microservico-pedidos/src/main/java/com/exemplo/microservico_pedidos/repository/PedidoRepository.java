package com.exemplo.microservico_pedidos.repository;

import com.exemplo.microservico_pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}