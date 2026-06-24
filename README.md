# java-angular-interview-lab

Projeto didatico para revisar Java, Spring Boot, REST, SOAP basico, Kafka, MongoDB, Maven, Docker, Kubernetes e Angular moderno.

## Status do ambiente

Ja verificado nesta maquina:

- Java: existe apenas Java Runtime 8.
- `javac`: ausente.
- Maven global: ausente, mas o backend tem Maven Wrapper.
- Node.js: `v22.15.1`.
- npm: `11.6.2`.
- Angular CLI global: `20.3.9`.
- Angular do projeto: `22.0.x`, exige Node `>=22.22.3`, `>=24.15.0` ou `>=26.0.0`.
- Docker e Docker Compose: instalados e funcionando depois de habilitar virtualizacao no BIOS/UEFI.
- kubectl e Minikube: ausentes.
- Git: instalado.

Veja `docs/setup-windows.md` para instalar o que falta.

## Estrutura

```text
backend/   Spring Boot + Maven
frontend/  Angular 22 didatico
docker/    Dockerfiles e README
k8s/       manifests Kubernetes
docs/      perguntas, setup e explicacoes
```

## Rodar backend

Requisitos: JDK 21, MongoDB e Kafka.

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

## Rodar frontend

Requisito: Node compativel com Angular 22.

```powershell
cd frontend
npm install
npm start
```

## Rodar com Docker Compose

Requisito: Docker Desktop.

```powershell
docker compose up --build
```

Depois do primeiro build, para subir em segundo plano:

```powershell
docker compose up -d
```

URLs:

- Frontend: `http://localhost:4200`
- Backend REST: `http://localhost:8080`

## Exemplos REST

Criar usuario:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/users -ContentType 'application/json' -Body '{"name":"Ana","email":"ana@email.com","role":"CUSTOMER"}'
```

Criar produto:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/products -ContentType 'application/json' -Body '{"name":"Livro Java","price":99.90,"stock":10}'
```

## Exemplo SOAP fake

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/soap/payment-status -ContentType 'text/xml' -Body '<soap:Envelope><soap:Body><PaymentStatusRequest><orderId>123</orderId></PaymentStatusRequest></soap:Body></soap:Envelope>'
```

## MongoDB Atlas

1. Crie uma conta em `https://www.mongodb.com/atlas`.
2. Crie um cluster gratuito.
3. Crie usuario/senha de banco.
4. Libere seu IP em Network Access.
5. Copie a connection string.
6. Rode o backend com:

```powershell
$env:MONGODB_URI="mongodb+srv://usuario:senha@cluster/interview_lab"
.\mvnw.cmd spring-boot:run
```

## Ordem sugerida de estudo

1. Leia `docs/setup-windows.md`.
2. Leia `backend/src/main/java/com/interviewlab/backend/learning`.
3. Leia `docs/patterns.md`.
4. Suba MongoDB e Kafka.
5. Teste os endpoints REST.
6. Crie um pedido e observe o evento Kafka.
7. Abra o Angular e relacione components, services, signals e templates.
8. Leia `docs/interview-questions.md` em voz alta como simulado.
