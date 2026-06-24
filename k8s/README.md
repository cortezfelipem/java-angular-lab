# Kubernetes

Manifests didaticos para Minikube.

## Rodar

```powershell
minikube start
minikube docker-env | Invoke-Expression
docker build -f docker/backend.Dockerfile -t java-angular-interview-lab-backend:local .
docker build -f docker/frontend.Dockerfile -t java-angular-interview-lab-frontend:local .
kubectl apply -f k8s/
kubectl get pods
minikube service frontend
```

## Conceitos

- Deployment: declara como rodar Pods e quantas replicas manter.
- Service: cria um nome de rede estavel para acessar Pods.
- ConfigMap: configuracao nao sensivel.
- Secret: dado sensivel codificado. Aqui e fake, apenas para estudo.
- Replicas: `backend.yaml` usa `replicas: 2` para demonstrar escala.
