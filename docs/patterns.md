# Design Patterns

## Singleton

Garante uma unica instancia. Use com cuidado; em Spring, muitos beans ja sao singleton por padrao.
Exemplo: `AppConfigSingleton`.

Pergunta de entrevista: qual o risco do Singleton?
Resposta: acoplamento global, dificuldade de teste e estado compartilhado indevido.

## Factory

Centraliza a criacao de objetos quando a escolha depende de regra.
Exemplo: `PaymentStrategyFactory`.

## Strategy

Troca um algoritmo sem mudar quem chama.
Exemplo: `PaymentStrategy`, `PixPaymentStrategy`, `CreditCardPaymentStrategy`.

## Builder

Ajuda a montar objetos com muitos campos opcionais.
Exemplo: `NotificationMessage`.

## Repository

Abstrai acesso a dados.
Exemplo: `UserRepository`, `ProductRepository`, `OrderRepository`.

## DTO

Define contratos de entrada e saida da API sem expor o Document diretamente.
Exemplo: `CreateUserRequest`, `UserResponse`.

## Dependency Injection

Entrega dependencias pelo construtor, facilitando teste e baixo acoplamento.
Exemplo: services recebem repositories no construtor.

## Service Layer

Camada onde ficam regras de negocio.
Exemplo: `OrderService` valida usuario, estoque e publica evento Kafka.
