# Docker

## Subir tudo

```powershell
docker compose up --build
```

Servicos:

- Backend: `http://localhost:8080`
- Frontend: `http://localhost:4200`
- MongoDB: `localhost:27017`
- Kafka: `localhost:9092`

## Testar MongoDB

```powershell
docker exec -it interview-lab-mongodb mongosh
use interview_lab
db.users.find()
```

## Testar Kafka

```powershell
docker exec -it interview-lab-kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic orders.created --from-beginning
```

Crie um pedido pela API e observe o evento chegando no consumidor.
