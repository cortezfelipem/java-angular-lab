# Backend

Spring Boot + Maven didatico para revisar Java, REST, MongoDB, Kafka e SOAP basico.

## Rodar local

1. Instale JDK 21.
2. Suba MongoDB e Kafka com Docker Compose na raiz do projeto.
3. Rode:

```powershell
.\mvnw.cmd spring-boot:run
```

## Endpoints principais

- `GET /api/users`, `POST /api/users`, `PUT /api/users/{id}`, `DELETE /api/users/{id}`
- `GET /api/products`, `POST /api/products`, `PUT /api/products/{id}`, `DELETE /api/products/{id}`
- `GET /api/orders`, `POST /api/orders`, `DELETE /api/orders/{id}`
- `POST /soap/payment-status` com XML simples.

## Camadas

- Controller: recebe HTTP e devolve status/resposta.
- Service: guarda regras de negocio.
- Repository: conversa com MongoDB.
- DTO: contrato de entrada/saida da API.
- Document: objeto salvo no MongoDB.

## Kafka

Quando um pedido e criado, `OrderService` publica `OrderCreatedEvent` no topico `orders.created`.
`OrderEventConsumer` escuta o mesmo topico e escreve o evento no log.
