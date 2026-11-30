-- =============================================================================
-- SafeRoute: SEED DA APRESENTAÇÃO (dados 100% fictícios)
--
-- Autossuficiente: roda num banco recém-criado pelas migrações V001..V005
-- (cria perfis, contas, equipes, histórico, ocorrências etc.) e também pode
-- ser rodado de novo a qualquer momento para "resetar" a demonstração:
-- apaga TUDO e recarrega.
--
-- O histórico (ago-nov/2026) tem datas fixas. As situações "ao vivo" (trilhas
-- em andamento, SOS aberto, busca em curso, pessoa localizada, atividade
-- preparada) são calculadas a partir do horário em que o script roda; por isso,
-- rodar de novo na manhã da apresentação deixa tudo com cara de "hoje".
--
-- Todas as contas usam a senha de teste: RotaSegura377 (ver README.md).
--
-- Docker (VM):  docker compose exec -T db psql -U postgres -d saferoute < db_seed/seed_apresentacao.sql
-- Local:        psql -h 127.0.0.1 -U postgres -d saferoute -f seed_apresentacao.sql
-- =============================================================================
\set ON_ERROR_STOP on
-- O arquivo é UTF-8; sem isto o psql do Windows lê como WIN1252 e quebra os acentos.
SET client_encoding = 'UTF8';
BEGIN;

-- 0) Limpeza total ---------------------------------------------------------------
TRUNCATE "sfrSetorBusca", "sfrOcorrenciaEmergencia", "sfrLocalizacaoGps", "sfrAtividade",
         "sfrPontoColaborativo", "sfrContatoEmergencia", "sfrMembroEquipe", "sfrEquipeResgate",
         "sfrUsuario", "sfrPerfil" RESTART IDENTITY CASCADE;

-- 1) Perfis --------------------------------------------------------------------------
INSERT INTO "sfrPerfil" ("idPerfil","nomePerfil","descricao") VALUES
 (1,'TRIL','Usuário comum praticante de trilhas e ecoturismo'),
 (2,'RESG','Membro autorizado de equipe de busca e salvamento'),
 (3,'ADMN','Administrador do sistema');

-- 2) Usuários --------------------------------------------------------------------------
-- Hash bcrypt de "RotaSegura377", igual para todas as contas fictícias.
CREATE TEMP TABLE _u (id bigint, perfil bigint, nome text, email text, nasc date, cidade text, endereco text, cad timestamp);
INSERT INTO _u VALUES
 -- administração
 (1,  3,'Administrador SafeRoute','admin@rotasegura.test','1990-01-01','Curitiba','Rua XV de Novembro, 1000 - Centro','2026-08-01 09:00'),
 -- contas da apresentação
 --   120: trilheiro apresentado (histórico grande, sem atividade ativa: prepara/inicia/SOS ao vivo)
 --   121: celular que fica com a banca (histórico curto, livre, pedido pendente na Equipe Alfa)
 (120,1,'Leonardo Martins','trilheiro@rotasegura.test','1998-06-15','Curitiba','Av. Visconde de Guarapuava, 2500 - Centro','2026-08-02 10:00'),
 (121,1,'Banca Avaliadora','banca@rotasegura.test','1980-01-01','Curitiba','Rua Imaculada Conceição, 1155 - Prado Velho','2026-11-28 09:00'),
 (220,2,'Resgatista Demonstração','resgate.demo@rotasegura.test','1989-03-22','Curitiba','Rua Marechal Deodoro, 630 - Centro','2026-08-05 10:05'),
 -- trilheiros
 (101,1,'Ana Paula Ribeiro','ana.ribeiro@rotasegura.test','1996-03-14','Curitiba','Rua Itupava, 1240 - Alto da XV','2026-08-20 19:12'),
 (102,1,'Lucas Ferreira','lucas.ferreira@rotasegura.test','1992-07-02','Curitiba','Av. Sete de Setembro, 3870 - Batel','2026-08-22 21:40'),
 (103,1,'Mariana Costa','mariana.costa@rotasegura.test','1999-11-21','São José dos Pinhais','Rua Joinville, 455 - Centro','2026-08-25 08:03'),
 (104,1,'Rafael Mendes','rafael.mendes@rotasegura.test','1988-01-09','Curitiba','Rua Mateus Leme, 2011 - Centro Cívico','2026-08-30 13:27'),
 (105,1,'Juliana Alves','juliana.alves@rotasegura.test','1994-05-30','Pinhais','Rua Jacob Macanhan, 87 - Centro','2026-09-02 18:55'),
 (106,1,'Pedro Henrique Lima','pedro.lima@rotasegura.test','2001-09-12','Curitiba','Rua Chile, 1530 - Rebouças','2026-09-03 22:10'),
 (107,1,'Camila Rocha','camila.rocha@rotasegura.test','1990-12-03','Colombo','Rua XV de Novembro, 320 - Centro','2026-09-10 10:44'),
 (108,1,'Thiago Nascimento','thiago.nascimento@rotasegura.test','1985-04-17','Curitiba','Rua Fernando Simas, 905 - Bigorrilho','2026-09-12 07:31'),
 (109,1,'Beatriz Souza','beatriz.souza@rotasegura.test','1997-08-08','Curitiba','Rua Padre Anchieta, 1820 - Bigorrilho','2026-09-14 20:02'),
 (110,1,'Gabriel Teixeira','gabriel.teixeira@rotasegura.test','1993-02-27','Araucária','Rua Pedro Druszcz, 210 - Centro','2026-09-15 12:40'),
 (111,1,'Larissa Moura','larissa.moura@rotasegura.test','2000-10-19','Curitiba','Rua Brigadeiro Franco, 2240 - Rebouças','2026-09-18 09:15'),
 (112,1,'Eduardo Pires','eduardo.pires@rotasegura.test','1982-12-12','Campo Largo','Rua Centenário, 1500 - Centro','2026-09-21 17:48'),
 (113,1,'Isabela Cardoso','isabela.cardoso@rotasegura.test','1995-04-04','Curitiba','Rua Comendador Araújo, 510 - Batel','2026-09-25 08:30'),
 (114,1,'Vinícius Barbosa','vinicius.barbosa@rotasegura.test','1991-07-29','Fazenda Rio Grande','Av. Brasil, 4200 - Eucaliptos','2026-10-01 21:05'),
 (115,1,'Natália Gomes','natalia.gomes@rotasegura.test','1998-01-23','Curitiba','Rua Bom Jesus, 300 - Juvevê','2026-10-03 11:11'),
 (116,1,'Felipe Andrade','felipe.andrade@rotasegura.test','1987-05-16','Quatro Barras','Av. Dom Pedro II, 800 - Centro','2026-10-06 19:27'),
 -- equipes de resgate
 (201,2,'Fernanda Oliveira','fernanda.oliveira@rotasegura.test','1987-06-25','Curitiba','Rua Desembargador Motta, 1702 - Mercês','2026-08-18 09:00'),
 (202,2,'Diego Martins','diego.martins@rotasegura.test','1991-02-11','Morretes','Rua Almirante Frederico de Oliveira, 66 - Centro','2026-08-18 09:20'),
 (203,2,'Bruno Carvalho','bruno.carvalho@rotasegura.test','1983-10-08','Campina Grande do Sul','Rua Vereador Eugênio Burkoski, 140 - Centro','2026-08-19 14:05'),
 (204,2,'Renata Duarte','renata.duarte@rotasegura.test','1990-09-30','Quatro Barras','Rua Bento Munhoz da Rocha, 77 - Centro','2026-08-19 15:30'),
 (205,2,'Marcelo Antunes','marcelo.antunes@rotasegura.test','1979-11-05','Antonina','Rua XV de Novembro, 140 - Centro','2026-08-20 08:45'),
 (206,2,'Patrícia Lopes','patricia.lopes@rotasegura.test','1986-04-12','Campina Grande do Sul','Rua Ângelo Mareschi, 55 - Jardim Paulista','2026-08-21 10:10'),
 (207,2,'Rodrigo Siqueira','rodrigo.siqueira@rotasegura.test','1984-08-18','Guaratuba','Rua Vieira dos Santos, 900 - Centro','2026-08-22 16:20'),
 (208,2,'Aline Kowalski','aline.kowalski@rotasegura.test','1992-12-01','Matinhos','Av. Paranaguá, 450 - Centro','2026-08-23 09:55');

INSERT INTO "sfrUsuario" ("idUsuario","idPerfil","nome","emailLogin","senha","dataNascimento","pais","estado","cidade","endereco","dataCadastro")
SELECT id, perfil, nome, email, '$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO', nasc, 'Brasil', 'PR', cidade, endereco, cad
  FROM _u;

-- 3) Contatos de emergência (só dígitos, com DDD) --------------------------------------
INSERT INTO "sfrContatoEmergencia" ("idUsuario","nomeContato","telefoneContato","dataCadastro") VALUES
 (120,'Cristina Martins (mãe)','41998871234','2026-08-02 10:05'),
 (120,'Júlia Bastos (namorada)','41991456782','2026-08-02 10:06'),
 (120,'Clube de Montanhismo (secretaria)','4132245090','2026-08-02 10:07'),
 (121,'Coordenação do Curso','4133301234','2026-11-28 09:05'),
 (121,'Contato de Emergência da Banca','41999990001','2026-11-28 09:06'),
 (101,'Helena Ribeiro (mãe)','41998214477','2026-08-20 19:20'),
 (101,'Gustavo Prado (namorado)','41991037852','2026-08-20 19:21'),
 (102,'Sandra Ferreira (mãe)','41997456120','2026-08-22 21:45'),
 (102,'Rodrigo Ferreira (irmão)','41988302214','2026-08-22 21:46'),
 (103,'Paulo Costa (pai)','41996658031','2026-08-25 08:10'),
 (104,'Beatriz Mendes (esposa)','41999127764','2026-08-30 13:30'),
 (105,'Marcos Alves (marido)','41987740326','2026-09-02 19:00'),
 (105,'Cláudia Alves (irmã)','41996120458','2026-09-02 19:02'),
 (106,'Regina Lima (mãe)','41995213389','2026-09-03 22:15'),
 (107,'Fábio Rocha (irmão)','41992876541','2026-09-10 10:50'),
 (108,'Luciana Nascimento (esposa)','41998543210','2026-09-12 07:35'),
 (108,'Otávio Nascimento (pai)','41984417726','2026-09-12 07:36'),
 (109,'Sérgio Souza (pai)','41991234870','2026-09-14 20:10'),
 (110,'Débora Teixeira (esposa)','41988765412','2026-09-15 12:45'),
 (111,'Vera Moura (mãe)','41997001122','2026-09-18 09:20'),
 (112,'Rosana Pires (esposa)','41995556677','2026-09-21 17:50'),
 (113,'Henrique Cardoso (irmão)','41993332211','2026-09-25 08:35'),
 (114,'Simone Barbosa (mãe)','41992221100','2026-10-01 21:10'),
 (115,'Caio Gomes (namorado)','41996667788','2026-10-03 11:15'),
 (116,'Márcia Andrade (esposa)','41994443322','2026-10-06 19:30');

-- 4) Equipes de resgate e membros --------------------------------------------------------
INSERT INTO "sfrEquipeResgate" ("idEquipe","idUsuarioLider","identificacaoEquipe","dataCadastro") VALUES
 (1, 202, 'Equipe Alfa - Serra do Mar',    '2026-08-18 10:00'),
 (2, 201, 'Equipe Bravo - Pico Paraná',    '2026-08-18 10:30'),
 (3, 207, 'Equipe Charlie - Litoral',      '2026-08-22 17:00'),
 (4,   1, 'Coordenação SafeRoute',         '2026-08-01 09:30');

-- Pedidos PENDENTES de propósito em todas as equipes: o admin aprova/recusa ao vivo
-- (inclusive o da conta da banca, na Equipe Alfa).
INSERT INTO "sfrMembroEquipe" ("idEquipe","idUsuario","statusMembro","dataCadastro") VALUES
 (1, 202, 'APRO', '2026-08-18 10:00'),
 (1, 203, 'APRO', '2026-08-19 15:00'),
 (1, 204, 'APRO', '2026-08-19 16:00'),
 (1, 220, 'APRO', '2026-08-05 11:00'),
 (1, 121, 'PEND', '2026-11-28 09:10'),
 (1, 114, 'PEND', '2026-11-27 19:22'),
 (2, 201, 'APRO', '2026-08-18 10:30'),
 (2, 205, 'APRO', '2026-08-20 09:00'),
 (2, 206, 'APRO', '2026-08-21 10:30'),
 (2, 106, 'PEND', '2026-11-20 20:14'),
 (2, 115, 'PEND', '2026-11-26 08:40'),
 (3, 207, 'APRO', '2026-08-22 17:00'),
 (3, 208, 'APRO', '2026-08-23 10:00'),
 (3, 110, 'RECU', '2026-10-02 18:40'),
 (3, 112, 'PEND', '2026-11-24 07:55'),
 (4,   1, 'APRO', '2026-08-01 09:30'),
 (4, 203, 'APRO', '2026-08-20 14:00'),
 (4, 206, 'APRO', '2026-08-21 11:00'),
 (4, 208, 'APRO', '2026-08-23 11:00'),
 (4, 116, 'PEND', '2026-11-25 21:03');

-- 5) Trilhas (ponto de partida -> ponto final) -----------------------------------------
-- dur = duração típica em minutos (ida e volta)
CREATE TEMP TABLE _trilha (cod int, nome text, lat0 float8, lon0 float8, lat1 float8, lon1 float8, dur int, acamp boolean);
INSERT INTO _trilha VALUES
 ( 1,'Pico Paraná',               -25.2232,-48.8236, -25.2525,-48.8113, 1560, true ),
 ( 2,'Conjunto Marumbi',          -25.4436,-48.9311, -25.4468,-48.9193,  490, false),
 ( 3,'Morro do Anhangava',        -25.3822,-49.0128, -25.3896,-49.0058,  170, false),
 ( 4,'Caminho do Itupava',        -25.4054,-49.0587, -25.4420,-48.9650,  340, false),
 ( 5,'Morro do Canal',            -25.4972,-48.9878, -25.5089,-48.9737,  225, false),
 ( 6,'Pico Itapiroca',            -25.2232,-48.8236, -25.2410,-48.8250,  380, false),
 ( 7,'Pico Caratuva',             -25.2232,-48.8236, -25.2385,-48.8317,  420, false),
 ( 8,'Salto dos Macacos',         -25.3955,-48.8565, -25.4060,-48.8840,  240, false),
 ( 9,'Morro Mãe Catira',          -25.3370,-48.8930, -25.3480,-48.8780,  300, false),
 (10,'Pico Ciririca',             -25.2232,-48.8236, -25.2840,-48.8390, 1700, true ),
 (11,'Salto Morato',              -25.1800,-48.2980, -25.1755,-48.2905,  120, false),
 (12,'Morro do Getúlio',          -25.1450,-48.8620, -25.1515,-48.8510,  260, false);

-- 6) Histórico: 66 atividades finalizadas (ago-nov/2026), distribuídas de forma determinística
CREATE TEMP TABLE _atv (id bigint, usu bigint, trilha int, ini timestamp, dur int, acamp boolean, part int, menores boolean, idades text, st text, prev_min int);

WITH usuarios AS (
  SELECT usu, row_number() OVER (ORDER BY usu) - 1 AS idx
    FROM (VALUES (101),(102),(103),(104),(105),(106),(107),(108),(109),(110),(111),(112),(113),(114),(115),(116)) v(usu)
)
INSERT INTO _atv
SELECT 1000 + n,
       u.usu,
       t.cod,
       date '2026-08-02' + ((n * 29) % 112) + time '05:00' + make_interval(mins => ((n * 37) % 150)),
       (t.dur * (0.85 + ((n * 13) % 30) / 100.0))::int,
       t.acamp,
       1 + (n % 4),
       (n % 9 = 0),
       CASE WHEN n % 9 = 0 THEN '10, 13' END,
       'FINA',
       NULL
  FROM generate_series(1, 66) n
  JOIN usuarios u ON u.idx = (n * 7) % 16
  JOIN _trilha t ON t.cod = 1 + (n * 5) % 12;

-- Leonardo (conta apresentada): 18 trilhas finalizadas, passando por todas as 12.
-- (id, trilha, início, fator de duração, participantes, menores, idades)
INSERT INTO _atv
SELECT v.id, 120, v.trilha, v.ini, (t.dur * v.fator)::int, t.acamp, v.part, v.menores, v.idades, 'FINA', NULL
  FROM (VALUES
         (3001, 3, timestamp '2026-08-03 07:10', 0.95, 2, false, NULL),
         (3002, 5, timestamp '2026-08-10 06:40', 1.05, 3, false, NULL),
         (3003, 2, timestamp '2026-08-16 05:50', 1.00, 2, false, NULL),
         (3004, 8, timestamp '2026-08-24 08:30', 0.90, 4, true,  '9, 12'),
         (3005, 4, timestamp '2026-08-31 06:15', 1.10, 2, false, NULL),
         (3006, 1, timestamp '2026-09-06 04:45', 0.97, 2, false, NULL),
         (3007, 9, timestamp '2026-09-14 07:00', 1.02, 3, false, NULL),
         (3008,11, timestamp '2026-09-20 09:15', 0.88, 5, true,  '7, 10, 13'),
         (3009,10, timestamp '2026-09-27 04:30', 1.08, 2, false, NULL),
         (3010, 6, timestamp '2026-10-04 06:20', 0.94, 1, false, NULL),
         (3011,12, timestamp '2026-10-11 07:40', 1.00, 2, false, NULL),
         (3012, 7, timestamp '2026-10-18 05:55', 0.92, 2, false, NULL),
         (3013, 3, timestamp '2026-10-25 07:05', 0.85, 1, false, NULL),
         (3014, 2, timestamp '2026-11-01 05:40', 1.12, 3, false, NULL),
         (3015, 5, timestamp '2026-11-08 06:30', 0.91, 2, false, NULL),
         (3016, 4, timestamp '2026-11-15 06:00', 0.98, 4, false, NULL),
         (3017, 1, timestamp '2026-11-21 04:50', 0.93, 3, false, NULL),
         (3018, 9, timestamp '2026-11-28 07:20', 0.96, 2, false, NULL)
       ) v(id, trilha, ini, fator, part, menores, idades)
  JOIN _trilha t ON t.cod = v.trilha;

-- Conta da banca: histórico curto.
INSERT INTO _atv
SELECT v.id, 121, v.trilha, v.ini, (t.dur * v.fator)::int, t.acamp, v.part, false, NULL, 'FINA', NULL
  FROM (VALUES
         (3101, 3, timestamp '2026-10-12 08:00', 1.05, 2),
         (3102,11, timestamp '2026-10-26 09:30', 0.95, 3),
         (3103, 5, timestamp '2026-11-09 07:15', 1.00, 2),
         (3104, 8, timestamp '2026-11-23 08:45', 0.92, 2)
       ) v(id, trilha, ini, fator, part)
  JOIN _trilha t ON t.cod = v.trilha;

-- Situações "ao vivo", relativas ao horário de carga (LOCALTIMESTAMP)
INSERT INTO _atv VALUES
 -- Lucas: em andamento, SOS em BUSCA (sem resposta, neblina)
 (2001,102, 6, date_trunc('minute', LOCALTIMESTAMP) - interval '3 hours 20 minutes', NULL, false, 1, false, NULL, 'INCD', 420),
 -- Camila: em andamento, SOS ABERTO há poucos minutos (ainda sem equipe)
 (2002,107, 5, date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours 10 minutes', NULL, false, 2, false, NULL, 'INCD', 290),
 -- Juliana: em andamento, SOS com PESSOA LOCALIZADA
 (2003,105, 2, date_trunc('minute', LOCALTIMESTAMP) - interval '6 hours',            NULL, false, 3, false, NULL, 'INCD', 600),
 -- Thiago: travessia com acampamento em andamento, tudo normal
 (2004,108, 1, date_trunc('minute', LOCALTIMESTAMP) - interval '1 day 5 hours',      NULL, true,  2, false, NULL, 'INCD', 2160),
 -- Isabela: em andamento, tudo normal
 (2005,113, 3, date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 15 minutes',  NULL, false, 2, false, NULL, 'INCD', 240),
 -- Ana Paula: preparada para amanhã cedo
 (2006,101, 9, date_trunc('day', LOCALTIMESTAMP) + interval '1 day 6 hours',         NULL, false, 2, false, NULL, 'PREP', 360),
 -- Gabriel: preparada para daqui a pouco, com menores
 (2007,110,11, date_trunc('minute', LOCALTIMESTAMP) + interval '2 hours',            NULL, false, 4, true, '8, 11', 'PREP', 200);

INSERT INTO "sfrAtividade" ("idAtividade","idUsuario","trilhaRegiao","horarioInicio","previsaoRetorno","possuiAcampamento","quantidadeParticipantes","presencaMenores","idadesMenores","statusAtividade","horarioFim","dataCadastro","dataAlteracao")
SELECT a.id, a.usu, t.nome, a.ini,
       a.ini + make_interval(mins => COALESCE(a.prev_min, CASE WHEN a.acamp THEN 1900 ELSE (a.dur * 1.15)::int + 30 END)),
       a.acamp, a.part, a.menores, a.idades, a.st,
       CASE WHEN a.st = 'FINA' THEN a.ini + make_interval(mins => a.dur) END,
       a.ini - interval '14 hours',
       CASE WHEN a.st = 'FINA' THEN a.ini + make_interval(mins => a.dur) WHEN a.st = 'INCD' THEN a.ini END
  FROM _atv a JOIN _trilha t ON t.cod = a.trilha;

-- 7) Trajetos GPS -----------------------------------------------------------------------
-- Finalizadas: ida até o ponto final na 1ª metade do tempo e volta na 2ª, com leve oscilação.
INSERT INTO "sfrLocalizacaoGps" ("idAtividade","latitude","longitude","dataHoraRegistro","sincronizado","dataCadastro")
SELECT a.id,
       t.lat0 + (t.lat1 - t.lat0) * f + 0.0008 * sin(g * 1.7 + a.id),
       t.lon0 + (t.lon1 - t.lon0) * f + 0.0008 * cos(g * 1.3 + a.id),
       a.ini + make_interval(mins => (a.dur * g / 30.0)::int),
       true,
       a.ini + make_interval(mins => (a.dur * g / 30.0)::int)
  FROM _atv a
  JOIN _trilha t ON t.cod = a.trilha
  CROSS JOIN LATERAL generate_series(0, 30) g
  CROSS JOIN LATERAL (SELECT CASE WHEN g <= 15 THEN g / 15.0 ELSE (30 - g) / 15.0 END AS f) ff
 WHERE a.st = 'FINA';

-- Em andamento: da largada até "agora", subindo em direção ao ponto final.
-- (fração do caminho já percorrida, intervalo entre pontos em minutos)
CREATE TEMP TABLE _andamento (id bigint, frac float8, passo int);
INSERT INTO _andamento VALUES (2001, 0.80, 10), (2002, 0.70, 8), (2003, 0.65, 12), (2004, 0.90, 45), (2005, 0.55, 6);

INSERT INTO "sfrLocalizacaoGps" ("idAtividade","latitude","longitude","dataHoraRegistro","sincronizado","dataCadastro")
SELECT a.id,
       t.lat0 + (t.lat1 - t.lat0) * an.frac * (k / n.total::float8) + 0.0006 * sin(k * 1.1),
       t.lon0 + (t.lon1 - t.lon0) * an.frac * (k / n.total::float8) + 0.0006 * cos(k * 0.9),
       a.ini + make_interval(mins => k * an.passo),
       true,
       a.ini + make_interval(mins => k * an.passo)
  FROM _atv a
  JOIN _trilha t ON t.cod = a.trilha
  JOIN _andamento an ON an.id = a.id
  CROSS JOIN LATERAL (SELECT GREATEST(1, (extract(epoch FROM (LOCALTIMESTAMP - a.ini)) / 60 / an.passo)::int) AS total) n
  CROSS JOIN LATERAL generate_series(0, n.total) k;

-- 8) Ocorrências de emergência ---------------------------------------------------------
-- Encerradas (histórico): SOS no meio do trajeto de algumas atividades finalizadas.
INSERT INTO "sfrOcorrenciaEmergencia" ("idOcorrencia","idAtividade","idUsuarioResponsavel","dataHoraAcionamento","latitudeEmergencia","longitudeEmergencia","statusOcorrencia","observacoes","dataCadastro","dataAlteracao")
SELECT o.id, a.id, o.resp,
       a.ini + make_interval(mins => (a.dur * 0.4)::int),
       t.lat0 + (t.lat1 - t.lat0) * 0.8, t.lon0 + (t.lon1 - t.lon0) * 0.8,
       'ENCE', o.obs,
       a.ini + make_interval(mins => (a.dur * 0.4)::int),
       a.ini + make_interval(mins => a.dur)
  FROM (VALUES
         (501, 1007, 202, 'Entorse no tornozelo na descida. Vítima localizada pela Equipe Alfa e acompanhada até a base.'),
         (502, 1019, 201, 'Queda em trecho de rocha molhada, escoriações leves. Equipe Bravo acompanhou até o estacionamento.'),
         (503, 1031, 207, 'Grupo perdido após a bifurcação, sem sinal de celular. Localizado pela Equipe Charlie ao anoitecer.'),
         (504, 1044, 202, 'Hipotermia leve após chuva forte no cume. Abrigada e conduzida para a descida pela Equipe Alfa.'),
         (505, 1058, 201, 'Desidratação e cãibras na subida. Atendida no local e liberada para descer acompanhada.'),
         (506, 3009, 201, 'Leonardo acionou o SOS com hipotermia leve após frente fria no Ciririca. Equipe Bravo chegou em 2h10 e acompanhou a descida.')
       ) o(id, atv, resp, obs)
  JOIN _atv a ON a.id = o.atv
  JOIN _trilha t ON t.cod = a.trilha;

-- Ao vivo
INSERT INTO "sfrOcorrenciaEmergencia" ("idOcorrencia","idAtividade","idUsuarioResponsavel","dataHoraAcionamento","latitudeEmergencia","longitudeEmergencia","statusOcorrencia","observacoes","dataCadastro","dataAlteracao")
SELECT o.id, a.id, o.resp, o.quando,
       t.lat0 + (t.lat1 - t.lat0) * o.frac, t.lon0 + (t.lon1 - t.lon0) * o.frac,
       o.st, o.obs, o.quando, o.alt
  FROM (VALUES
         (601, 2001::bigint, 202::bigint, date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 5 minutes', 0.80, 'BUSC',
          'Sem resposta após o acionamento. Última posição próxima à bifurcação Itapiroca/Caratuva; neblina forte no local.',
          date_trunc('minute', LOCALTIMESTAMP) - interval '50 minutes'),
         (602, 2002::bigint, NULL::bigint, date_trunc('minute', LOCALTIMESTAMP) - interval '8 minutes', 0.70, 'ABER',
          NULL,
          NULL::timestamp),
         (603, 2003::bigint, 201::bigint, date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours 30 minutes', 0.65, 'LOCA',
          'Participante com suspeita de fratura no punho. Grupo localizado pela Equipe Bravo; descida em andamento.',
          date_trunc('minute', LOCALTIMESTAMP) - interval '40 minutes')
       ) o(id, atv, resp, quando, frac, st, obs, alt)
  JOIN _atv a ON a.id = o.atv
  JOIN _trilha t ON t.cod = a.trilha;

-- 9) Setores de busca (grade de 100 x 100 m ancorada no ponto do SOS) ------------------
-- Encerradas: setores ao redor verificados.
INSERT INTO "sfrSetorBusca" ("idOcorrencia","idEquipe","linha","coluna","statusSetor","dataCadastro","dataAlteracao")
SELECT o."idOcorrencia",
       CASE o."idUsuarioResponsavel" WHEN 202 THEN 1 WHEN 201 THEN 2 ELSE 3 END,
       l, c, 'VERI',
       o."dataHoraAcionamento" + interval '30 minutes',
       o."dataHoraAcionamento" + make_interval(mins => 50 + (l + 1) * 15 + (c + 1) * 10)
  FROM "sfrOcorrenciaEmergencia" o
  CROSS JOIN generate_series(-1, 1) l
  CROSS JOIN generate_series(-1, 1) c
 WHERE o."statusOcorrencia" = 'ENCE'
   AND (abs(l) + abs(c) <= 1);

-- 601 (em busca): grade 5x5 com setores verificados, em busca e não verificados.
INSERT INTO "sfrSetorBusca" ("idOcorrencia","idEquipe","linha","coluna","statusSetor","dataCadastro","dataAlteracao")
SELECT 601,
       CASE WHEN st = 'NAOV' THEN NULL WHEN (l + c) % 2 = 0 THEN 1 ELSE 2 END,
       l, c, st,
       date_trunc('minute', LOCALTIMESTAMP) - interval '50 minutes',
       CASE WHEN st = 'NAOV' THEN NULL ELSE date_trunc('minute', LOCALTIMESTAMP) - make_interval(mins => 5 + (l + 2) * 6 + (c + 2) * 3) END
  FROM generate_series(-2, 2) l
  CROSS JOIN generate_series(-2, 2) c
  CROSS JOIN LATERAL (SELECT CASE
           WHEN abs(l) + abs(c) <= 1 THEN 'VERI'
           WHEN abs(l) <= 1 AND abs(c) <= 1 THEN 'BUSC'
           WHEN l = -2 AND c >= 0 THEN 'BUSC'
           ELSE 'NAOV' END AS st) s;

-- 603 (pessoa localizada): busca encerrada no 4º setor.
INSERT INTO "sfrSetorBusca" ("idOcorrencia","idEquipe","linha","coluna","statusSetor","dataCadastro","dataAlteracao") VALUES
 (603, 2,  0, 0, 'VERI', date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours 10 minutes', date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 45 minutes'),
 (603, 2,  0, 1, 'VERI', date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours 5 minutes',  date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 30 minutes'),
 (603, 2, -1, 0, 'VERI', date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours',            date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 10 minutes'),
 (603, 2,  1, 1, 'VERI', date_trunc('minute', LOCALTIMESTAMP) - interval '1 hour 40 minutes',  date_trunc('minute', LOCALTIMESTAMP) - interval '45 minutes'),
 (603, NULL, 1, 0, 'NAOV', date_trunc('minute', LOCALTIMESTAMP) - interval '2 hours 10 minutes', NULL);

-- 10) Pontos colaborativos ------------------------------------------------------------
INSERT INTO "sfrPontoColaborativo" ("idUsuario","tipoPonto","descricao","latitude","longitude","dataRegistro","statusAtivo","dataCadastro") VALUES
 (104,'AGUA','Bica de água limpa logo antes do acampamento A1',             -25.2330,-48.8180,'2026-09-19 08:40',true, '2026-09-19 08:40'),
 (104,'ABRG','Área de acampamento A2, espaço para cerca de 6 barracas',       -25.2470,-48.8125,'2026-09-19 15:10',true, '2026-09-19 15:10'),
 (106,'PERG','Trecho exposto com grampos; rocha escorregadia quando molhada', -25.2505,-48.8118,'2026-11-14 10:22',true, '2026-11-14 10:22'),
 (102,'AGUA','Riacho ao lado da trilha, água corrente o ano todo',           -25.4450,-48.9260,'2026-09-13 08:15',true, '2026-09-13 08:15'),
 (101,'PERG','Corrente de apoio solta no trecho final do Olimpo',            -25.4462,-48.9205,'2026-10-25 09:50',true, '2026-10-25 09:50'),
 (105,'DESM','Deslizamento após as chuvas de outubro; passagem estreita',     -25.4235,-49.0080,'2026-10-04 09:30',true, '2026-10-04 09:30'),
 (108,'CACH','Cachoeira com poço raso, boa para pausa',                      -25.4380,-48.9900,'2026-11-15 10:05',true, '2026-11-15 10:05'),
 (107,'CACH','Salto dos Macacos: poço fundo, cuidado com a correnteza',      -25.4058,-48.8835,'2026-10-12 11:00',true, '2026-10-12 11:00'),
 (108,'ALTC','Desvio sinalizado com fitas: trilha original interditada',      -25.2380,-48.8240,'2026-10-18 08:10',true, '2026-10-18 08:10'),
 (103,'BLOQ','Árvore caída bloqueando a trilha (já removida)',               -25.3860,-49.0090,'2026-09-27 08:45',false,'2026-09-27 08:45'),
 (101,'ABRG','Rocha no cume que protege do vento, bom ponto de descanso',    -25.3893,-49.0060,'2026-09-06 09:05',true, '2026-09-06 09:05'),
 (102,'AGUA','Última água confiável antes do cume do Caratuva',              -25.2330,-48.8290,'2026-11-01 08:30',true, '2026-11-01 08:30'),
 (106,'PERG','Bifurcação mal sinalizada; seguir as fitas amarelas',          -25.5030,-48.9810,'2026-10-05 07:40',true, '2026-10-05 07:40'),
 (109,'CACH','Poço do Mãe Catira, água gelada e cristalina',                 -25.3430,-48.8850,'2026-09-28 11:20',true, '2026-09-28 11:20'),
 (109,'PERG','Raízes expostas e lama na descida; usar bastão',               -25.3455,-48.8810,'2026-09-28 13:05',true, '2026-09-28 13:05'),
 (110,'AGUA','Nascente sinalizada com placa do parque',                      -25.1770,-48.2950,'2026-10-11 10:00',true, '2026-10-11 10:00'),
 (110,'CACH','Salto Morato: queda de 100 m, mirante a 200 m do centro de visitantes',-25.1757,-48.2908,'2026-10-11 10:40',true,'2026-10-11 10:40'),
 (111,'ABRG','Gruta rasa que abriga 3 pessoas da chuva',                     -25.1490,-48.8560,'2026-10-19 09:15',true, '2026-10-19 09:15'),
 (111,'BLOQ','Ponte de madeira quebrada; atravessar pelo leito do rio',      -25.1475,-48.8590,'2026-10-19 08:20',true, '2026-10-19 08:20'),
 (112,'DESM','Barranco cedeu na margem da trilha do Ciririca',               -25.2600,-48.8300,'2026-10-26 12:30',true, '2026-10-26 12:30'),
 (112,'AGUA','Último ponto de água antes do Ciririca',                       -25.2700,-48.8340,'2026-10-26 14:10',true, '2026-10-26 14:10'),
 (113,'ALTC','Trilha nova contorna a área de reflorestamento',               -25.3840,-49.0110,'2026-10-30 08:00',true, '2026-10-30 08:00'),
 (114,'PERG','Abelhas no oco da árvore ao lado da placa do km 3',            -25.4200,-49.0200,'2026-11-02 09:45',true, '2026-11-02 09:45'),
 (115,'ABRG','Casa de pedra do Itupava, abrigo histórico',                   -25.4300,-48.9900,'2026-11-05 10:30',true, '2026-11-05 10:30'),
 (116,'AGUA','Riacho do Marumbi, ótimo para reabastecer',                    -25.4440,-48.9280,'2026-11-09 07:50',true, '2026-11-09 07:50'),
 (116,'BLOQ','Deslizamento fechou a variante do Abrolhos (temporário)',      -25.4475,-48.9170,'2026-11-09 11:15',false,'2026-11-09 11:15'),
 (120,'CACH','Cachoeirinha a 10 min da trilha principal do Anhangava',     -25.3880,-49.0080,'2026-08-03 08:20',true, '2026-08-03 08:20'),
 (120,'AGUA','Bica no início da subida do Morro do Canal',                  -25.4985,-48.9862,'2026-08-10 07:05',true, '2026-08-10 07:05'),
 (120,'PERG','Trecho de lajes lisas no Marumbi; evitar com chuva',           -25.4455,-48.9240,'2026-08-16 08:40',true, '2026-08-16 08:40'),
 (120,'ABRG','Abrigo de pedra no Itupava, cabe um grupo de 8',              -25.4210,-49.0150,'2026-08-31 09:10',true, '2026-08-31 09:10'),
 (120,'ALTC','Trilha do A1 foi desviada pela direita após deslizamento',     -25.2350,-48.8170,'2026-09-06 07:30',true, '2026-09-06 07:30'),
 (120,'CACH','Poço com cachoeira no Mãe Catira, ótimo para banho',          -25.3440,-48.8840,'2026-09-14 10:15',true, '2026-09-14 10:15'),
 (120,'DESM','Barranco instável na subida do Ciririca',                     -25.2650,-48.8320,'2026-09-27 08:05',true, '2026-09-27 08:05'),
 (120,'BLOQ','Bambuzal caído fechando a trilha do Getúlio (já liberado)',  -25.1480,-48.8570,'2026-10-11 09:00',false,'2026-10-11 09:00'),
 (120,'AGUA','Riacho antes da bifurcação Itapiroca/Caratuva',               -25.2310,-48.8280,'2026-10-18 07:20',true, '2026-10-18 07:20'),
 (121,'CACH','Mirante da cachoeira do Salto Morato',                        -25.1760,-48.2915,'2026-10-26 10:30',true, '2026-10-26 10:30'),
 (203,'PERG','Área sem sinal de celular: avisar o grupo antes de entrar',     -25.2400,-48.8250,'2026-09-30 16:00',true, '2026-09-30 16:00'),
 (207,'ABRG','Base da Equipe Charlie no Salto Morato (rádio VHF)',           -25.1790,-48.2970,'2026-08-25 09:00',true, '2026-08-25 09:00'),
 (202,'ALTC','Rota de evacuação pela Fazenda Pico Paraná',                   -25.2250,-48.8200,'2026-09-05 10:00',true, '2026-09-05 10:00');

-- 11) Ajuste das sequências -----------------------------------------------------------
SELECT setval('"sfrPerfil_idPerfil_seq"',                   (SELECT max("idPerfil") FROM "sfrPerfil"));
SELECT setval('"sfrUsuario_idUsuario_seq"',                 (SELECT max("idUsuario") FROM "sfrUsuario"));
SELECT setval('"sfrAtividade_idAtividade_seq"',             (SELECT max("idAtividade") FROM "sfrAtividade"));
SELECT setval('"sfrOcorrenciaEmergencia_idOcorrencia_seq"', (SELECT max("idOcorrencia") FROM "sfrOcorrenciaEmergencia"));
SELECT setval('"sfrEquipeResgate_idEquipe_seq"',            (SELECT max("idEquipe") FROM "sfrEquipeResgate"));

COMMIT;
