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

**As 3 contas da apresentação:**

| Uso | Conta | O que tem |
|---|---|---|
| Trilheiro apresentado | **trilheiro@rotasegura.test** (Leonardo Martins) | 18 trilhas finalizadas nas 12 trilhas (ago.–nov.), ~560 pontos de GPS, 9 pontos colaborativos, 3 contatos, 1 SOS encerrado no histórico. **Sem atividade ativa**: livre para preparar, iniciar e acionar SOS ao vivo. |
| Grupos (admin) | **admin@rotasegura.test** | Vê as 3 ocorrências ativas e as 4 equipes; líder da "Coordenação SafeRoute" (aparece como Minha equipe); **6 pedidos pendentes** para aprovar/recusar ao vivo, incluindo o da conta da banca. |
| Celular da banca | **banca@rotasegura.test** (Banca Avaliadora) | 4 trilhas finalizadas, 2 contatos, 1 ponto. Livre para preparar/iniciar/SOS. Pedido **pendente** na Equipe Alfa. |

Demais contas:

| Perfil | Conta | Situação na demonstração |
|---|---|---|
| Resgate | resgate.demo@rotasegura.test | membro da Equipe Alfa |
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

- 28 usuários (18 trilheiros, 9 de resgate, 1 admin) e 25 contatos de emergência.
- 4 equipes (Alfa, Bravo, Charlie, Coordenação) com membros aprovados, pendentes e recusados.
- 12 trilhas da Serra do Mar e do litoral do PR, com 88 atividades finalizadas entre ago. e nov./2026
  (o que alimenta o tempo médio de cada trilha) e cerca de 2.700 pontos de GPS.
- 5 trilhas em andamento e 2 preparadas.
- 9 ocorrências: 6 encerradas no histórico, 1 aberta, 1 em busca (grade 5x5 com setores verificados,
  em busca e não verificados) e 1 com pessoa localizada.
- 39 pontos colaborativos de todos os tipos (3 inativos).

## `seed_dados_ficticios.sql` (antigo, só banco local)

Mantém as contas de login locais (id 1 a 5) e limpa o resto. Depende dessas contas já existirem,
por isso não funciona num banco novo. Prefira o `seed_apresentacao.sql`.
