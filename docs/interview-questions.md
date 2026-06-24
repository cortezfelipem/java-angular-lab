# Perguntas de entrevista

## Java basico

**O que e uma classe?** Um molde que define atributos e metodos de objetos.

**O que e encapsulamento?** Esconder detalhes internos e expor acesso controlado por metodos.

**Quando usar `final`?** Para impedir reatribuicao de variavel, sobrescrita de metodo ou heranca de classe.

**O que e `static`?** Algo pertence a classe, nao a uma instancia especifica.

**Record substitui classe?** Nao. Record e excelente para dados imutaveis simples; classes continuam melhores para entidades com comportamento mutavel.

**Optional deve ser usado em atributos?** Normalmente nao. E mais comum em retornos de metodos para representar ausencia.

## OOP

**Heranca ou composicao?** Prefira composicao quando puder. Heranca serve melhor para relacao "e um".

**Polimorfismo em uma frase?** Chamar o mesmo contrato e obter comportamentos diferentes.

**Overload vs override?** Overload muda assinatura no mesmo tipo; override redefine metodo herdado.

## Spring Boot

**O que o Spring Boot entrega?** Auto configuracao, servidor embutido, convencoes e starters.

**Controller, Service e Repository?** Controller fala HTTP, Service regra de negocio, Repository dados.

**Por que injetar por construtor?** Facilita teste, imutabilidade e deixa dependencias obrigatorias claras.

## REST

**GET pode alterar dados?** Nao deveria. GET deve ser seguro e idempotente.

**POST vs PUT?** POST cria ou dispara processamento; PUT substitui/atualiza recurso conhecido e tende a ser idempotente.

**Por que usar DTO?** Para proteger o modelo interno e controlar contrato da API.

## SOAP

**SOAP e REST sao iguais?** Nao. SOAP e protocolo baseado em XML; REST e estilo arquitetural sobre recursos.

**Quando ainda aparece SOAP?** Bancos, governo, seguradoras e sistemas corporativos legados.

## Maven

**O que e `pom.xml`?** Arquivo que declara dependencias, plugins e metadados do projeto.

**O que e Maven Wrapper?** Scripts `mvnw`/`mvnw.cmd` que baixam e usam uma versao definida do Maven.

## MongoDB

**Document vs Entity?** Em Mongo falamos Document porque o registro e um documento BSON/JSON-like.

**Mongo e relacional?** Nao. Ele e document-oriented e flexivel em schema.

## Kafka

**Producer e Consumer?** Producer publica eventos; Consumer le eventos de topicos.

**O que e um topico?** Um log distribuido onde mensagens sao gravadas por categoria.

**Kafka e fila?** Pode resolver casos de fila, mas e mais precisamente uma plataforma de streaming/event log.

## Docker

**Imagem vs container?** Imagem e o pacote; container e a execucao dessa imagem.

**Docker Compose serve para que?** Subir varios servicos juntos em ambiente local.

## Kubernetes

**Pod, Deployment e Service?** Pod roda containers; Deployment gerencia replicas; Service da acesso estavel aos Pods.

**ConfigMap vs Secret?** ConfigMap guarda configuracao comum; Secret guarda valores sensiveis.

## Angular moderno

**O que mudou depois do Angular 12?** Standalone components, signals, nova sintaxe de template, `inject()`, builders mais modernos e menor dependencia de NgModules.

**Standalone substitui NgModule?** Para muitos apps novos, sim. NgModules ainda existem e aparecem em projetos antigos.

**O que sao signals?** Primitivas reativas sincrona para estado local e derivado.

**Quando usar RxJS e quando usar signals?** RxJS e otimo para eventos assíncronos e streams; signals sao otimas para estado de UI e valores derivados.
