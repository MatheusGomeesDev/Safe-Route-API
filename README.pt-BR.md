<div align="center">

# SafeRoute API

**Backend de uma plataforma de segurança para trilheiros e de apoio a buscas e resgates em áreas remotas.**

[English](README.md) · [Português](README.pt-BR.md)

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)
![AWS](https://img.shields.io/badge/AWS-EC2-FF9900?logo=amazonwebservices&logoColor=white)

</div>

O SafeRoute (*Rota Segura*) ajuda o trilheiro a planejar a saída, gravar o percurso por GPS e acionar
o SOS mesmo sem sinal, e ajuda as equipes de resgate a coordenar a busca. Este repositório tem a API
REST; o aplicativo está em [Safe-Route-APP](https://github.com/MatheusGomeesDev/Safe-Route-APP).

Protótipo funcional desenvolvido como Trabalho de Conclusão de Curso (Projeto Interdisciplinar V) do
curso de Tecnologia em Análise e Desenvolvimento de Sistemas da Universidade Tuiuti do Paraná
(Curitiba), em 2026.

<div align="center">
  <img src="docs/screenshots/sos.png" width="230" alt="Confirmação de SOS no app">
  &nbsp;
  <img src="docs/screenshots/teams.png" width="230" alt="Ocorrências ativas e equipes de resgate">
  &nbsp;
  <img src="docs/screenshots/rescue-grid.png" width="230" alt="Grid de busca sobre a área da ocorrência">
</div>

## Destaques

- **Grid de setores de busca.** A área em volta da ocorrência é dividida em células de 100 m × 100 m
  ancoradas na posição da vítima. As equipes ativam, assumem e marcam as células como verificadas,
  para ninguém vasculhar o mesmo setor duas vezes. Uma restrição única no banco impede que duas
  equipes criem a mesma célula ao mesmo tempo.
- **SOS offline-first.** Sem sinal, o app guarda o SOS e os pontos de GPS numa fila local. A API
  aceita o envio de GPS em lote e grava o horário em que o SOS foi acionado de fato, não o horário
  em que chegou ao servidor.
- **Segurança.** Autenticação JWT sem sessão, senhas com BCrypt e três perfis (trilheiro, equipe de
  resgate e administrador). Cada serviço confere se o usuário é o dono ou tem o perfil certo antes
  de devolver a atividade, o histórico de localização ou os dados pessoais de alguém. O segredo do
  JWT não tem valor padrão e a API não sobe sem ele.
- **Arquitetura em camadas e multi-módulo.** Módulos Maven `commons` → `persistence` → `api`,
  organizados por funcionalidade (controller, service, repository). Ver
  [docs/ARCHITECTURE.pt-BR.md](docs/ARCHITECTURE.pt-BR.md).
- **Pronta para deploy.** Um Dockerfile multi-stage e o Docker Compose sobem o PostgreSQL, as
  migrações e uma massa de dados de demonstração com um único comando. Publicada na AWS (EC2).

## Arquitetura

```mermaid
flowchart LR
    App["SafeRoute App<br/>(Flutter)"] -- "REST + JWT" --> API
    subgraph EC2["AWS EC2 · Docker Compose"]
        API["SafeRoute API<br/>(Spring Boot)"] --> DB[("PostgreSQL")]
    end
    App -. "fila offline<br/>(SQLite)" .-> App
```

## Tecnologias

| Área | Tecnologia |
|---|---|
| Linguagem e framework | Java 21, Spring Boot 4 (Web MVC, Data JPA, Security, Validation) |
| Banco de dados | PostgreSQL 16, migrações SQL versionadas |
| Autenticação | JWT (`com.auth0:java-jwt`), BCrypt |
| Build | Maven multi-módulo |
| Infraestrutura | Docker, Docker Compose, AWS EC2 |
| Testes | JUnit 5, Mockito |

## Como rodar

**Pré-requisito:** Docker com Docker Compose.

```bash
git clone https://github.com/MatheusGomeesDev/Safe-Route-API.git
cd Safe-Route-API
cp .env.example .env     # defina DB_PASSWORD e um JWT_SECRET com no mínimo 32 caracteres
docker compose up -d --build
```

A API fica em `http://localhost:8080/api`. Na primeira subida o banco é criado, as migrações são
aplicadas e os dados de demonstração são carregados. Para gerar o segredo: `openssl rand -hex 32`.

<details>
<summary>Rodando sem Docker</summary>

Pré-requisitos: Java 21 e PostgreSQL 14 ou mais novo.

```bash
createdb -U postgres saferoute
for f in api/src/main/resources/db/migration/V*.sql; do psql -U postgres -d saferoute -f "$f"; done
psql -U postgres -d saferoute -f db_seed/seed_apresentacao.sql

cp .env.example .env     # preencha DB_PASSWORD e JWT_SECRET
./mvnw install -DskipTests
./mvnw -pl api spring-boot:run
```

Por padrão a API conecta em `127.0.0.1:5432/saferoute` com o usuário `postgres`; para mudar, defina
`DB_URL` e `DB_USERNAME`.
</details>

### Contas de demonstração

A massa de dados tem 28 usuários fictícios, equipes de resgate, histórico em trilhas reais da Serra
do Mar paranaense, ocorrências em andamento e pontos colaborativos. Todas as contas usam a senha
`RotaSegura377`.

| Conta | O que testar |
|---|---|
| `trilheiro@rotasegura.test` | Trilheiro com histórico, livre para preparar uma trilha e acionar o SOS |
| `admin@rotasegura.test` | Administrador: ocorrências ativas, equipes e pedidos de entrada pendentes |
| `banca@rotasegura.test` | Trilheiro sem atividade, com um pedido pendente numa equipe |

Lista completa de contas e cenários: [db_seed/README.pt-BR.md](db_seed/README.pt-BR.md).

## Visão geral da API

Todas as rotas ficam sob `/api`. Só login e cadastro são públicos; o resto exige
`Authorization: Bearer <token>`.

| Recurso | Rotas |
|---|---|
| Autenticação | `POST /auth/login`, `POST /auth/cadastro` |
| Usuários | `GET /usuarios/me`, `GET /usuarios/{id}` |
| Atividades | `POST /atividades/preparar`, `PUT /atividades/{id}/iniciar`, `PUT /atividades/{id}/finalizar`, `GET /atividades/ativa`, `GET /atividades/historico`, `GET /atividades/{id}`, `GET /atividades/tempo-medio?trilha=` |
| Localizações | `POST /localizacoes`, `POST /localizacoes/lote`, `GET /localizacoes/atividade/{id}`, `GET /localizacoes/atividade/{id}/ultima` |
| Contatos de emergência | `GET /contatos/me`, `GET /contatos/usuario/{id}`, `POST /contatos`, `DELETE /contatos/{id}` |
| Ocorrências (SOS) | `POST /ocorrencias/sos`, `GET /ocorrencias/ativas`, `GET /ocorrencias/{id}/detalhes`, `PUT /ocorrencias/{id}/status` |
| Grupos e equipes | `GET /grupos/ocorrencias`, `GET /grupos/equipes`, `GET /grupos/equipes/minha`, `POST /grupos/equipes`, `POST /grupos/equipes/{id}/solicitar`, `GET /grupos/equipes/{id}/solicitacoes`, `PUT /grupos/solicitacoes/{id}/aprovar`, `PUT /grupos/solicitacoes/{id}/recusar` |
| Busca e resgate | `GET /resgate/ocorrencias`, `GET /resgate/ocorrencias/{id}`, `PUT /resgate/ocorrencias/{id}/status`, `POST /resgate/ocorrencias/{id}/setores/ativar`, `GET /resgate/ocorrencias/{id}/setores`, `PUT /resgate/setores/{id}/assumir`, `PUT /resgate/setores/{id}/status`, `GET /resgate/equipes`, `GET /resgate/equipes/minha` |
| Pontos colaborativos | `POST /pontos`, `GET /pontos?tipo=`, `PUT /pontos/{id}/inativar` |

## Testes

```bash
./mvnw test
```

Os testes de regra de negócio usam Mockito e não precisam de banco. O teste de inicialização do
contexto (`SafeRouteApiApplicationTests`) precisa do PostgreSQL rodando e do `.env`.

## Deploy

O protótipo rodou numa instância EC2 da AWS com Docker Compose e Elastic IP. Passo a passo em
[DEPLOY.pt-BR.md](DEPLOY.pt-BR.md).

## Próximos passos

O SafeRoute reduz o risco dos dois cenários que motivaram o projeto (falta de sinal em campo e o
trilheiro que não volta no horário), mas não os elimina. Estes são os próximos passos que a equipe
mapeou durante o desenvolvimento.

**Funcionalidades de segurança**
- [ ] **Alerta de atraso.** A previsão de retorno já é gravada com cada atividade; o próximo passo é
  uma rotina no servidor que gere um alerta quando a atividade não for finalizada até esse horário
  mais uma margem de tolerância. É a prioridade número um.
- [ ] **Notificações automáticas.** Avisar os contatos de emergência (SMS, push ou e-mail) quando um
  SOS for acionado, e avisar as equipes de resgate quando uma ocorrência for criada. Hoje as duas
  coisas dependem de alguém abrir o app.
- [ ] **Estado *Cancelada* para a ocorrência**, para encerrar um falso alarme como tal.
- [ ] **SOS sem atividade preparada**, e um jeito de um familiar comunicar um desaparecimento.
- [ ] **Guia de retorno** que sugira um caminho de volta com base no trajeto já gravado.
- [ ] **Tela de gestão de perfis**, para o administrador dar o perfil de Equipe de Resgate pelo app,
  e não direto no banco.
- [ ] **Moderação comunitária dos pontos colaborativos e das trilhas.** Hoje qualquer usuário
  autenticado pode marcar um ponto como inativo. A ideia é a própria comunidade de trilheiros manter
  pontos e trilhas atualizados, votando e avaliando cada um, com a confiabilidade subindo ou caindo
  conforme essas avaliações.
- [ ] **Integração com os canais oficiais de emergência** (193 / Corpo de Bombeiros), definindo quem
  opera o painel de resgate numa operação real.
- [ ] **A longo prazo:** comunicação por satélite e inteligência artificial para priorizar os setores
  de busca.

**Melhorias técnicas**
- [ ] Chave de idempotência no SOS, para um reenvio da fila offline nunca criar uma ocorrência
  duplicada.
- [ ] Controle de concorrência otimista (`@Version`) quando duas equipes assumem o mesmo setor ao
  mesmo tempo.
- [ ] Colunas `TIMESTAMPTZ`, precisão do GPS gravada em cada ponto e restrições `CHECK` nos status e
  nas coordenadas.
- [ ] HTTPS com um proxy reverso com TLS na frente da API.
- [ ] Validações pendentes: execução no iOS e medição do consumo de bateria em campo.