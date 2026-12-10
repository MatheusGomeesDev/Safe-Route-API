# Demo data

[English](README.md) · [Português](README.pt-BR.md)

All names, e-mails, phone numbers and addresses are made up. **Do not use in production.**

## `seed_apresentacao.sql`

Self-contained: it creates roles, accounts, teams, history, incidents, search sectors and map points
in a database freshly created by the migrations. With Docker it runs automatically on the **first**
start of the PostgreSQL container (`initdb/01_migracoes_e_seed.sh`).

It can be run again at any time to **reset the demo** (it wipes and reloads everything). The "live"
situations (open SOS, ongoing search, hikes in progress, planned activities) are computed from the
time the script runs, so it is worth running it again shortly before a demo:

```bash
# with Docker, from the project folder
docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql

# with a local PostgreSQL
psql -h 127.0.0.1 -U postgres -d saferoute -f db_seed/seed_apresentacao.sql
```

### Accounts (password for all: `RotaSegura377`)

**The 3 main demo accounts:**

| Use | Account | What it has |
|---|---|---|
| Featured hiker | **trilheiro@rotasegura.test** (Leonardo Martins) | 18 finished hikes across the 12 trails (Aug–Nov), ~560 GPS points, 9 collaborative points, 3 contacts and 1 closed SOS in the history. **No active activity**: free to plan, start and trigger an SOS live. |
| Groups (admin) | **admin@rotasegura.test** | Sees the 3 active incidents and the 4 teams; leader of "Coordenação SafeRoute" (shown as My team); **6 pending requests** to approve or reject live, including the one from the evaluator account. |
| Evaluator's phone | **banca@rotasegura.test** (Banca Avaliadora) | 4 finished hikes, 2 contacts, 1 point. Free to plan, start and trigger an SOS. **Pending** request to join Equipe Alfa. |

Other accounts:

| Role | Account | Situation in the demo |
|---|---|---|
| Rescue | resgate.demo@rotasegura.test | member of Equipe Alfa |
| Hiker | lucas.ferreira@rotasegura.test | hiking Pico Itapiroca, **SOS with search in progress** (#601) |
| Hiker | camila.rocha@rotasegura.test | hiking Morro do Canal, **SOS open** for 8 min (#602) |
| Hiker | juliana.alves@rotasegura.test | hiking Marumbi, **person found** (#603) |
| Hiker | thiago.nascimento@rotasegura.test | Pico Paraná traverse with camping, no issues |
| Hiker | isabela.cardoso@rotasegura.test | hiking Anhangava, no issues |
| Hiker | ana.ribeiro@rotasegura.test | activity **planned** for tomorrow (Mãe Catira) |
| Hiker | gabriel.teixeira@rotasegura.test | activity **planned** in 2 hours, with minors |
| Hiker | pedro.lima@rotasegura.test | **pending** request to join Equipe Bravo |
| Rescue | diego.martins@rotasegura.test | leader of Equipe Alfa |
| Rescue | fernanda.oliveira@rotasegura.test | leader of Equipe Bravo |
| Rescue | rodrigo.siqueira@rotasegura.test | leader of Equipe Charlie (1 pending request, 1 rejected) |

Other hikers: mariana.costa, rafael.mendes, beatriz.souza, larissa.moura, eduardo.pires,
vinicius.barbosa, natalia.gomes, felipe.andrade. Other rescuers: bruno.carvalho, renata.duarte,
marcelo.antunes, patricia.lopes, aline.kowalski (all `@rotasegura.test`).

### What gets loaded

- 28 users (18 hikers, 9 rescuers, 1 admin) and 25 emergency contacts.
- 4 teams (Alfa, Bravo, Charlie, Coordenação) with approved, pending and rejected members.
- 12 trails in the Serra do Mar and on the coast of Paraná, with 88 activities finished between
  August and November 2026 (which feed each trail's average duration) and about 2,700 GPS points.
- 5 hikes in progress and 2 planned.
- 9 incidents: 6 closed in the history, 1 open, 1 with a search in progress (5×5 grid with verified,
  in-progress and unverified sectors) and 1 with the person found.
- 39 collaborative points of every type (3 inactive).
