# Microserviços em Java — Sistema de Pedidos e Estoque

Projeto acadêmico da unidade curricular **Desenvolvimento de Sistemas** (Curso Técnico em Desenvolvimento de Sistemas), com o professor **Gerson Trindade**, sobre arquitetura de microserviços em Java com Spring Boot.

O sistema é composto por dois microserviços **completamente independentes**, cada um com seu próprio código-fonte, porta e banco de dados, que se comunicam entre si via **Feign Client**.

## Arquitetura

```
┌──────────────────────┐        Feign Client (HTTP)        ┌──────────────────────┐
│  microservico-pedidos │ ─────────────────────────────────▶│  microservico-estoque │
│      porta 8082       │◀───────────────────────────────── │      porta 8081       │
│   H2: pedidosdb        │                                   │   H2: estoquedb        │
└──────────────────────┘                                   └──────────────────────┘
```

- **microservico-estoque** (Microserviço A): gerencia os produtos e a quantidade disponível.
- **microservico-pedidos** (Microserviço B): recebe pedidos de compra e consulta o Estoque via Feign antes de aprovar ou rejeitar a venda.

## Tecnologias

- Java 17
- Spring Boot 4.x (Spring Web MVC, Spring Data JPA)
- Spring Cloud OpenFeign
- Banco H2 em memória (um por serviço, totalmente isolados)
- Maven

## Estrutura do repositório

```
.
├── microservico-estoque/     # Microserviço A — Catálogo/Estoque (porta 8081)
├── microservico-pedidos/     # Microserviço B — Pedidos (porta 8082)
└── README.md                 # este arquivo
```

Cada projeto tem seu próprio `README.md` com detalhes específicos de endpoints e execução.

## Como rodar o projeto completo

Os dois serviços precisam estar rodando ao mesmo tempo, em terminais separados. **Suba o Estoque primeiro.**

**Terminal 1 — Estoque:**
```bash
cd microservico-estoque
mvn spring-boot:run
```

**Terminal 2 — Pedidos:**
```bash
cd microservico-pedidos
mvn spring-boot:run
```

Aguarde a mensagem `Tomcat started on port ...` em cada terminal antes de testar.

## Testando a integração

### 1. Consultar produto (Microserviço A)
```
GET http://localhost:8081/produtos/1
```
Retorna o produto em JSON, ou `404` se o ID não existir.

### 2. Criar pedido aprovado (Microserviço B → consulta o A via Feign)
```
POST http://localhost:8082/pedidos
Content-Type: application/json

{ "produtoId": 1, "quantidadePedida": 3 }
```
Produto 1 tem 10 unidades em estoque → resposta `201 Created` com `"status": "APROVADO"`.

### 3. Criar pedido rejeitado
```json
{ "produtoId": 2, "quantidadePedida": 1 }
```
Produto 2 tem 0 unidades em estoque → `"status": "REJEITADO"`.

### 4. Simular queda do Estoque (resiliência a falhas)
1. Derrube o `microservico-estoque` (`Ctrl+C` no terminal dele).
2. Repita o `POST /pedidos` do passo 2.
3. Em vez de estourar erro `500`, o pedido é salvo com `"status": "INDISPONIVEL"` — a exceção do Feign (`FeignException`) é tratada no `PedidoService`, evitando que a falha do Microserviço A derrube a experiência do cliente no Microserviço B.

### 5. Console do banco H2 (opcional)
```
http://localhost:8081/h2-console
```
JDBC URL: `jdbc:h2:mem:estoquedb` · Usuário: `sa` · Senha: (em branco)

## Dados de teste (carregados via `data.sql` no Estoque)

| id | nome           | preço   | quantidadeEstoque |
|----|----------------|---------|--------------------|
| 1  | Notebook Gamer | 4500.00 | 10                 |
| 2  | Mouse sem fio  | 89.90   | 0                  |

## Autora

Djulia Sabrina Preti — Curso Técnico em Desenvolvimento de Sistemas
