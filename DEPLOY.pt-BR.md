# Deploy na AWS (EC2 + Docker Compose)

[English](DEPLOY.md) · [Português](DEPLOY.pt-BR.md)

Roteiro usado para publicar a API do SafeRoute numa instância EC2.

**Arquitetura:** 1 instância EC2 com Docker Compose e 2 containers (PostgreSQL 16 e a API Spring
Boot). O IP é fixo via Elastic IP. Os containers sobem sozinhos quando a instância liga
(`restart: unless-stopped` e Docker habilitado no boot).

O `Dockerfile` compila os módulos Maven (`commons`, `persistence`, `api`) dentro do próprio build,
então a instância só precisa do Docker, sem Java nem Maven.

## 1. Criar a instância

No console da AWS, **EC2 → Launch Instance**:

- **AMI:** Ubuntu Server 22.04 ou 24.04 LTS.
- **Tipo:** `t3.small` no mínimo. O build do Maven é pesado; se ficar lento, use `t3.medium`.
- **Key pair:** crie um e guarde o `.pem`.
- **Security Group:**
  - porta **22** (SSH), origem "Meu IP";
  - porta **8080** (API), origem `0.0.0.0/0`. É a porta que o app chama.
- **Storage:** 16 GB bastam.

## 2. Instalar o Docker

```bash
ssh -i sua-chave.pem ubuntu@<IP_PUBLICO>

sudo apt-get update
sudo apt-get install -y docker.io docker-compose-v2 git
sudo systemctl enable --now docker
sudo usermod -aG docker ubuntu
# saia e entre de novo no SSH (ou rode `newgrp docker`) para usar o docker sem sudo
```

## 3. Clonar e configurar

```bash
git clone https://github.com/MatheusGomeesDev/Safe-Route-API.git
cd Safe-Route-API

cp .env.example .env
nano .env
```

Preencha o `.env` com valores reais:

| Variável | Valor |
|---|---|
| `DB_PASSWORD` | senha do PostgreSQL |
| `JWT_SECRET` | segredo aleatório com **no mínimo 32 caracteres**. Sem ele a API não sobe. Para gerar: `openssl rand -hex 32` |

O `.env` está no `.gitignore` e nunca vai para o repositório.

## 4. Subir os containers

```bash
docker compose up -d --build
docker compose ps
```

A primeira subida demora alguns minutos (baixa as imagens e compila o projeto). Na primeira vez o
banco é criado vazio, recebe as migrações `V001…V005` e o seed de demonstração
([db_seed/README.pt-BR.md](db_seed/README.pt-BR.md)). Para subir sem os dados de demonstração, defina
`CARREGAR_SEED=false` no `.env` antes da primeira subida.

Teste rápido de dentro da instância:

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"emailLogin":"trilheiro@rotasegura.test","senha":"RotaSegura377"}'
```

Se voltar `200` com um token, a API e o banco estão funcionando.

## 5. Fixar o IP (Elastic IP)

**EC2 → Network & Security → Elastic IPs → Allocate Elastic IP address**, depois
**Actions → Associate Elastic IP address** e escolha a instância. O endereço passa a ser o mesmo
mesmo quando a instância é parada e ligada de novo.

## 6. Apontar o app para a instância

O endereço da API é definido no build do app, sem mudar o código:

```bash
flutter build apk --release --dart-define=API_BASE_URL=http://<ELASTIC_IP>:8080/api
```

## 7. Operação

| Tarefa | Comando |
|---|---|
| Ver os containers | `docker compose ps` |
| Ver o log da API | `docker compose logs -f api` |
| Atualizar a API depois de um `git pull` | `docker compose up -d --build api` |
| Resetar os dados de demonstração | `docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql` |
| Apagar tudo, inclusive o banco | `docker compose down -v` |

Banco e API rodam no fuso `America/Sao_Paulo` (definido no `docker-compose.yml`). Sem isso, os
horários aparecem 3 horas adiantados no app.

## Limitações deste deploy

- A API é servida em HTTP simples na porta 8080, sem TLS. Para produção, o caminho é colocar um
  proxy reverso com HTTPS (Nginx com Let's Encrypt, ou um Application Load Balancer com certificado
  do ACM) e tirar o `usesCleartextTraffic` do app Android.
- As contas do seed usam uma senha de teste conhecida. Num ambiente aberto ao público, suba com
  `CARREGAR_SEED=false`.
