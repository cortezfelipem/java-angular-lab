# Setup Windows

## Diagnostico desta maquina

- Java: encontrado apenas Runtime Java 8 (`java version "1.8.0_411"`).
- `javac`: nao encontrado. Falta JDK no PATH.
- `JAVA_HOME`: nao configurado como JDK; PATH aponta para atalhos Oracle Java 8.
- Maven: `mvn` nao encontrado. O projeto inclui Maven Wrapper (`backend/mvnw.cmd`).
- Node.js: `v22.15.1`.
- npm: `11.6.2`.
- Angular CLI global: `20.3.9`.
- Angular do projeto: `22.0.x`; Angular CLI local: `22.0.4`.
- Docker: instalado (`29.5.3`) e engine validado com `docker info`.
- Docker Compose: instalado (`v5.1.4`).
- Docker Desktop: funcionando depois de habilitar virtualizacao no BIOS/UEFI.
- WSL: configurado para versao padrao 2.
- kubectl: nao encontrado.
- Minikube: nao encontrado.
- Git: `2.51.0.windows.2`.

## Instalar JDK 21

1. Baixe Temurin JDK 21: `https://adoptium.net/temurin/releases/?version=21`.
2. Instale marcando a opcao para configurar `JAVA_HOME`, se aparecer.
3. Reabra o PowerShell.
4. Valide:

```powershell
java -version
javac -version
$env:JAVA_HOME
```

## Instalar Maven

O projeto funciona com `backend/mvnw.cmd`, mas para entrevistas e uso geral vale instalar Maven:

```powershell
winget install Apache.Maven
mvn -version
```

## Atualizar Node para Angular 22

Angular CLI 22 exige Node `>=22.22.3`, `>=24.15.0` ou `>=26.0.0`.

```powershell
winget install OpenJS.NodeJS.LTS
node -v
npm -v
npm install -g @angular/cli@22
ng version
```

## Instalar Docker Desktop

```powershell
winget install Docker.DockerDesktop
```

Depois abra o Docker Desktop uma vez e valide:

```powershell
docker -v
docker compose version
docker info
```

Se aparecer `Virtualization support not detected`, habilite virtualizacao no BIOS/UEFI e confirme que WSL2/Virtual Machine Platform estao habilitados no Windows. Depois reinicie a maquina e teste `docker info` novamente.

## Instalar kubectl e Minikube

```powershell
winget install Kubernetes.kubectl
winget install Kubernetes.minikube
kubectl version --client
minikube version
```
