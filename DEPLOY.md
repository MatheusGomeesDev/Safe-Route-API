# Deploying to AWS (EC2 + Docker Compose)

[English](DEPLOY.md) · [Português](DEPLOY.pt-BR.md)

How the SafeRoute API was published on an EC2 instance.

**Architecture:** 1 EC2 instance running Docker Compose with 2 containers (PostgreSQL 16 and the
Spring Boot API). The IP is fixed with an Elastic IP. The containers start on their own when the
instance boots (`restart: unless-stopped` and Docker enabled at boot).

The `Dockerfile` compiles the Maven modules (`commons`, `persistence`, `api`) inside the build itself,
so the instance only needs Docker, not Java or Maven.

## 1. Create the instance

In the AWS console, **EC2 → Launch Instance**:

- **AMI:** Ubuntu Server 22.04 or 24.04 LTS.
- **Type:** at least `t3.small`. The Maven build is heavy; if it gets slow, use `t3.medium`.
- **Key pair:** create one and keep the `.pem` file.
- **Security Group:**
  - port **22** (SSH), source "My IP";
  - port **8080** (API), source `0.0.0.0/0`. This is the port the app calls.
- **Storage:** 16 GB is enough.

## 2. Install Docker

```bash
ssh -i your-key.pem ubuntu@<PUBLIC_IP>

sudo apt-get update
sudo apt-get install -y docker.io docker-compose-v2 git
sudo systemctl enable --now docker
sudo usermod -aG docker ubuntu
# log out and back in (or run `newgrp docker`) to use docker without sudo
```

## 3. Clone and configure

```bash
git clone https://github.com/MatheusGomeesDev/Safe-Route-API.git
cd Safe-Route-API

cp .env.example .env
nano .env
```

Fill in the `.env` with real values:

| Variable | Value |
|---|---|
| `DB_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | random secret with **at least 32 characters**. The API won't start without it. To generate one: `openssl rand -hex 32` |

The `.env` file is in `.gitignore` and never goes to the repository.

## 4. Start the containers

```bash
docker compose up -d --build
docker compose ps
```

The first start takes a few minutes (it pulls the images and compiles the project). The first time,
the database is created empty and receives the `V001…V005` migrations and the demo data
([db_seed/README.md](db_seed/README.md)). To start without demo data, set `CARREGAR_SEED=false` in
the `.env` before the first start.

Quick check from inside the instance:

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"emailLogin":"trilheiro@rotasegura.test","senha":"RotaSegura377"}'
```

A `200` response with a token means the API and the database are working.

## 5. Fix the IP (Elastic IP)

**EC2 → Network & Security → Elastic IPs → Allocate Elastic IP address**, then
**Actions → Associate Elastic IP address** and pick the instance. The address stays the same even
when the instance is stopped and started again.

## 6. Point the app to the instance

The API address is set when building the app, with no code changes:

```bash
flutter build apk --release --dart-define=API_BASE_URL=http://<ELASTIC_IP>:8080/api
```

## 7. Operations

| Task | Command |
|---|---|
| List the containers | `docker compose ps` |
| Follow the API log | `docker compose logs -f api` |
| Update the API after a `git pull` | `docker compose up -d --build api` |
| Reset the demo data | `docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql` |
| Remove everything, including the database | `docker compose down -v` |

The database and the API run in the `America/Sao_Paulo` time zone (set in `docker-compose.yml`).
Without it, times show up 3 hours ahead in the app.

## Limitations of this deployment

- The API is served over plain HTTP on port 8080, without TLS. For production, put a reverse proxy
  with HTTPS in front of it (Nginx with Let's Encrypt, or an Application Load Balancer with an ACM
  certificate) and remove `usesCleartextTraffic` from the Android app.
- The demo accounts use a well-known test password. On a publicly reachable environment, start
  with `CARREGAR_SEED=false`.
