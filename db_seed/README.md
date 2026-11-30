# Dados fictícios

Todos os nomes, e-mails, telefones e endereços são inventados. **Não usar em produção.**

## `seed_apresentacao.sql` (o da apresentação e da AWS)

Autossuficiente: cria perfis, contas, equipes, histórico, ocorrências, setores e pontos num banco
recém-criado pelas migrações. No Docker ele roda sozinho na **primeira** subida do container do
Postgres (`initdb/01_migracoes_e_seed.sh`).

Pode ser rodado de novo a qualquer momento para **resetar a demonstração** (apaga tudo e recarrega).
As situações "ao vivo" (SOS aberto, busca em curso, trilhas em andamento, atividades preparadas)
são calculadas a partir da hora em que o script roda. Por isso vale rodar de novo na manhã da
apresentação:

```bash
# na VM, dentro da pasta do projeto
docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql
```

Local:

```powershell
& "C:\Program Files\PostgreSQL\14\bin\psql.exe" -h 127.0.0.1 -U postgres -d saferoute -f seed_apresentacao.sql
```

### Contas (senha de todas: `RotaSegura377`)

| Perfil | Conta | Situação na demonstração |
|---|---|---|
| Administrador | admin@rotasegura.test | |
| Trilheiro | **trilheiro.demo@rotasegura.test** | sem atividade ativa: livre para preparar/iniciar/SOS ao vivo |
| Resgate | **resgate.demo@rotasegura.test** | membro da Equipe Alfa |
| Trilheiro | lucas.ferreira@rotasegura.test | em trilha no Pico Itapiroca, **SOS em busca** (#601) |
| Trilheiro | camila.rocha@rotasegura.test | em trilha no Morro do Canal, **SOS aberto** há 8 min (#602) |
| Trilheiro | juliana.alves@rotasegura.test | em trilha no Marumbi, **pessoa localizada** (#603) |
| Trilheiro | thiago.nascimento@rotasegura.test | travessia do Pico Paraná com acampamento, normal |
| Trilheiro | isabela.cardoso@rotasegura.test | em trilha no Anhangava, normal |
| Trilheiro | ana.ribeiro@rotasegura.test | atividade **preparada** para amanhã (Mãe Catira) |
| Trilheiro | gabriel.teixeira@rotasegura.test | atividade **preparada** daqui a 2h, com menores |
| Trilheiro | pedro.lima@rotasegura.test | pedido **pendente** na Equipe Bravo |
| Resgate | diego.martins@rotasegura.test | líder da Equipe Alfa |
| Resgate | fernanda.oliveira@rotasegura.test | líder da Equipe Bravo |
| Resgate | rodrigo.siqueira@rotasegura.test | líder da Equipe Charlie (1 pedido pendente, 1 recusado) |

Outros trilheiros: mariana.costa, rafael.mendes, beatriz.souza, larissa.moura, eduardo.pires,
vinicius.barbosa, natalia.gomes, felipe.andrade. Outros resgatistas: bruno.carvalho, renata.duarte,
marcelo.antunes, patricia.lopes, aline.kowalski (todos `@rotasegura.test`).

### O que vem carregado

- 27 usuários (17 trilheiros, 9 de resgate, 1 admin) e 22 contatos de emergência.
- 3 equipes (Alfa, Bravo, Charlie) com membros aprovados, pendentes e recusados.
- 12 trilhas da Serra do Mar e do litoral do PR, com 66 atividades finalizadas entre ago. e nov./2026
  (5 a 6 por trilha, o que alimenta o tempo médio da trilha) e cerca de 2 mil pontos de GPS.
- 5 trilhas em andamento e 2 preparadas.
- 8 ocorrências: 5 encerradas no histórico, 1 aberta, 1 em busca (grade 5x5 com setores verificados,
  em busca e não verificados) e 1 com pessoa localizada.
- 30 pontos colaborativos de todos os tipos (2 inativos).

## `seed_dados_ficticios.sql` (antigo, só banco local)

Mantém as contas de login locais (id 1 a 5) e limpa o resto. Depende dessas contas já existirem,
por isso não funciona num banco novo. Prefira o `seed_apresentacao.sql`.
