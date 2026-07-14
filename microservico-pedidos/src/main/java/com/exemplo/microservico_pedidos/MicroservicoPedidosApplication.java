package com.exemplo.microservico_pedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroservicoPedidosApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicoPedidosApplication.class, args);
	}

}
