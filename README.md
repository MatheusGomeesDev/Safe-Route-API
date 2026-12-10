<div align="center">

# SafeRoute API

**Backend for a hiker safety and search-and-rescue platform for remote areas.**

[English](README.md) · [Português](README.pt-BR.md)

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![AWS](https://img.shields.io/badge/AWS-EC2-FF9900?logo=amazonwebservices&logoColor=white)

</div>

SafeRoute (*Rota Segura*) helps hikers plan their trips, record their route by GPS and trigger an
SOS even without signal, and helps rescue teams coordinate the search. This repository contains
the REST API; the mobile app lives in [Safe-Route-APP](https://github.com/MatheusGomeesDev/Safe-Route-APP).

It was built as the capstone project (TCC) of the Systems Analysis and Development program at
Universidade Tuiuti do Paraná (Curitiba, Brazil) in 2026, and is a working prototype.

<div align="center">
  <img src="docs/screenshots/sos.png" width="230" alt="SOS confirmation in the app">
  &nbsp;
  <img src="docs/screenshots/teams.png" width="230" alt="Active incidents and rescue teams">
  &nbsp;
  <img src="docs/screenshots/rescue-grid.png" width="230" alt="Search grid over the incident area">
</div>

## Highlights

- **Search grid.** The area around an incident is split into 100 m × 100 m cells anchored on the
  victim's position. Rescue teams activate, claim and mark cells as verified, so nobody searches the
  same sector twice. A database unique constraint keeps two teams from creating the same cell at
  the same time.
- **Offline-first SOS.** The app queues SOS alerts and GPS points locally when there is no signal.
  The API accepts batched GPS uploads and stores the moment the SOS was actually triggered, not the
  moment it reached the server.
- **Security.** Stateless JWT authentication, BCrypt-hashed passwords and three roles (hiker, rescue
  team, admin). Every service checks ownership or role before returning someone's activity,
  location history or personal data. The JWT secret has no default value and the API refuses to
  start without one.
- **Layered, multi-module design.** Maven modules `commons` → `persistence` → `api`, organized by
  feature (controller, service, repository). See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).
- **Ready to deploy.** A multi-stage Dockerfile and Docker Compose bring up PostgreSQL, the schema
  migrations and a realistic demo dataset with a single command. Deployed on AWS EC2.

## Architecture

```mermaid
flowchart LR
    App["SafeRoute App<br/>(Flutter)"] -- "REST + JWT" --> API
    subgraph EC2["AWS EC2 · Docker Compose"]
        API["SafeRoute API<br/>(Spring Boot)"] --> DB[("PostgreSQL")]
    end
    App -. "offline queue<br/>(SQLite)" .-> App
```

## Tech stack

| Area | Technology |
|---|---|
| Language and framework | Java 21, Spring Boot 4 (Web MVC, Data JPA, Security, Validation) |
| Database | PostgreSQL 16, versioned SQL migrations |
| Authentication | JWT (`com.auth0:java-jwt`), BCrypt |
| Build | Maven multi-module |
| Infrastructure | Docker, Docker Compose, AWS EC2 |
| Tests | JUnit 5, Mockito |

## Getting started

**Requirements:** Docker with Docker Compose.

```bash
git clone https://github.com/MatheusGomeesDev/Safe-Route-API.git
cd Safe-Route-API
cp .env.example .env     # set DB_PASSWORD and a JWT_SECRET with at least 32 characters
docker compose up -d --build
```

The API is available at `http://localhost:8080/api`. On first start the database is created, the
migrations are applied and the demo data is loaded. To generate a secret: `openssl rand -hex 32`.

<details>
<summary>Running without Docker</summary>

Requirements: Java 21 and PostgreSQL 14+.

```bash
createdb -U postgres saferoute
for f in api/src/main/resources/db/migration/V*.sql; do psql -U postgres -d saferoute -f "$f"; done
psql -U postgres -d saferoute -f db_seed/seed_apresentacao.sql

cp .env.example .env     # fill in DB_PASSWORD and JWT_SECRET
./mvnw install -DskipTests
./mvnw -pl api spring-boot:run
```

The API connects to `127.0.0.1:5432/saferoute` as `postgres` by default; override it with `DB_URL`
and `DB_USERNAME`.
</details>

### Demo accounts

The demo dataset has 28 fictional users, rescue teams, hiking history on real trails of the Serra
do Mar (Paraná, Brazil), ongoing incidents and collaborative map points. All accounts use the
password `RotaSegura377`.

| Account | What to try |
|---|---|
| `trilheiro@rotasegura.test` | Hiker with history, free to plan a trip and trigger an SOS |
| `admin@rotasegura.test` | Admin: active incidents, teams and pending join requests |
| `banca@rotasegura.test` | Hiker with no activity and a pending team request |

Full list of accounts and scenarios: [db_seed/README.md](db_seed/README.md).

## API overview

All routes are under `/api`. Only login and sign-up are public; everything else requires
`Authorization: Bearer <token>`.

| Resource | Routes |
|---|---|
| Auth | `POST /auth/login`, `POST /auth/cadastro` |
| Users | `GET /usuarios/me`, `GET /usuarios/{id}` |
| Activities | `POST /atividades/preparar`, `PUT /atividades/{id}/iniciar`, `PUT /atividades/{id}/finalizar`, `GET /atividades/ativa`, `GET /atividades/historico`, `GET /atividades/{id}`, `GET /atividades/tempo-medio?trilha=` |
| GPS locations | `POST /localizacoes`, `POST /localizacoes/lote`, `GET /localizacoes/atividade/{id}`, `GET /localizacoes/atividade/{id}/ultima` |
| Emergency contacts | `GET /contatos/me`, `GET /contatos/usuario/{id}`, `POST /contatos`, `DELETE /contatos/{id}` |
| Incidents (SOS) | `POST /ocorrencias/sos`, `GET /ocorrencias/ativas`, `GET /ocorrencias/{id}/detalhes`, `PUT /ocorrencias/{id}/status` |
| Groups and teams | `GET /grupos/ocorrencias`, `GET /grupos/equipes`, `GET /grupos/equipes/minha`, `POST /grupos/equipes`, `POST /grupos/equipes/{id}/solicitar`, `GET /grupos/equipes/{id}/solicitacoes`, `PUT /grupos/solicitacoes/{id}/aprovar`, `PUT /grupos/solicitacoes/{id}/recusar` |
| Search and rescue | `GET /resgate/ocorrencias`, `GET /resgate/ocorrencias/{id}`, `PUT /resgate/ocorrencias/{id}/status`, `POST /resgate/ocorrencias/{id}/setores/ativar`, `GET /resgate/ocorrencias/{id}/setores`, `PUT /resgate/setores/{id}/assumir`, `PUT /resgate/setores/{id}/status`, `GET /resgate/equipes`, `GET /resgate/equipes/minha` |
| Collaborative points | `POST /pontos`, `GET /pontos?tipo=`, `PUT /pontos/{id}/inativar` |

The domain is in Portuguese, so route and field names are too.

## Tests

```bash
./mvnw test
```

Business-rule tests use Mockito and need no database. The context test (`SafeRouteApiApplicationTests`)
needs PostgreSQL running and the `.env` file.

## Deployment

The prototype ran on an AWS EC2 instance with Docker Compose and an Elastic IP. Step-by-step guide:
[DEPLOY.md](DEPLOY.md).

## Roadmap

SafeRoute reduces the risk of the two scenarios that motivated it (no signal in the field and a
hiker who doesn't come back on time), but does not eliminate them. These are the next steps the team
mapped during development.

**Safety features**
- [ ] **Overdue alert.** The expected return time is already stored with each activity; the next step
  is a server job that raises an alert when an activity isn't finished by then plus a tolerance
  margin. This is the top priority.
- [ ] **Automatic notifications.** Notify emergency contacts (SMS, push or e-mail) when an SOS is
  triggered, and notify rescue teams when a new incident is created. Today both depend on someone
  opening the app.
- [ ] **Cancelled state for incidents**, so a false alarm can be closed as such.
- [ ] **SOS without a planned activity**, and a way for a relative to report a missing person.
- [ ] **Backtrack guide** suggesting a way back based on the route already recorded.
- [ ] **Role management screen**, so an admin can grant the rescue-team role in the app instead of
  directly in the database.
- [ ] **Community moderation of collaborative points and trails.** Today any signed-in user can
  mark a point as inactive. The plan is for the hiking community to keep points and trails up to
  date by voting on and rating them, with each one's reliability rising or falling with those
  ratings.
- [ ] **Integration with official emergency services** (193 / fire department), defining who
  operates the rescue panel in a real operation.
- [ ] **Longer term:** satellite communication and AI to prioritize search sectors.

**Technical improvements**
- [ ] Idempotency key on SOS requests, so a resend from the offline queue can never create a
  duplicate incident.
- [ ] Optimistic locking (`@Version`) when two teams claim the same sector at the same time.
- [ ] `TIMESTAMPTZ` columns, GPS accuracy stored with each point, and `CHECK` constraints for status
  values and coordinates.
- [ ] HTTPS through a reverse proxy with TLS in front of the API.
- [ ] Validation still pending: running on iOS and measuring battery use in the field.
