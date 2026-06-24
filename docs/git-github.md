# Git e GitHub

## Primeiro commit

```powershell
git status
git add .
git commit -m "Create interview lab"
```

## Criar repositorio no GitHub

1. Acesse `https://github.com/new`.
2. Crie um repositorio vazio chamado `java-angular-interview-lab`.
3. Nao marque README, `.gitignore` ou license, porque o projeto ja tem arquivos locais.

## Conectar o remoto

```powershell
git remote add origin https://github.com/SEU_USUARIO/java-angular-interview-lab.git
git branch -M main
git push -u origin main
```

## Comandos que caem em entrevista

- `git status`: mostra arquivos alterados.
- `git add`: prepara arquivos para commit.
- `git commit`: cria um ponto de historico.
- `git push`: envia commits para o remoto.
- `git pull`: baixa alteracoes do remoto.
- `git branch`: lista ou cria branches.
- `git checkout`/`git switch`: troca de branch.
