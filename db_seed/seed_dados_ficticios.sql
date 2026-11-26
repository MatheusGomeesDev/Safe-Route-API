-- =============================================================================
-- Rota Segura / SafeRoute — limpeza e carga de DADOS FICTÍCIOS para demonstração
-- Uso exclusivo no banco LOCAL de desenvolvimento (nunca em produção).
--
-- * Mantém as contas de login da equipe (idUsuario 1 a 5) e os perfis.
-- * Apaga atividades, GPS, ocorrências, setores, equipes, contatos e pontos.
-- * Cria usuários, equipes, histórico de trilhas, pontos colaborativos e
--   ocorrências fictícios. Nomes, e-mails, telefones e endereços são inventados.
-- * Todas as contas fictícias usam a mesma senha de teste (ver README.md).
--
-- Rodar:  psql -h 127.0.0.1 -U postgres -d saferoute -f seed_dados_ficticios.sql
-- =============================================================================
BEGIN;

-- 1) Limpeza --------------------------------------------------------------------
DELETE FROM "sfrSetorBusca";
DELETE FROM "sfrOcorrenciaEmergencia";
DELETE FROM "sfrLocalizacaoGps";
DELETE FROM "sfrAtividade";
DELETE FROM "sfrPontoColaborativo";
DELETE FROM "sfrContatoEmergencia";
DELETE FROM "sfrMembroEquipe";
DELETE FROM "sfrEquipeResgate";
DELETE FROM "sfrUsuario" WHERE "idUsuario" > 5;

UPDATE "sfrUsuario" SET pais = 'Brasil', estado = 'PR', cidade = 'Curitiba'
 WHERE "idUsuario" IN (4, 5) AND cidade IS NULL;

-- 2) Usuários fictícios ------------------------------------------------------------
-- Senha (bcrypt) da conta de teste comum a todos os fictícios
INSERT INTO "sfrUsuario" ("idUsuario","idPerfil","nome","emailLogin","senha","dataNascimento","pais","estado","cidade","endereco","dataCadastro") VALUES
 (101,1,'Ana Paula Ribeiro','ana.ribeiro@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1996-03-14','Brasil','PR','Curitiba','Rua Itupava, 1240 - Alto da XV','2026-08-20 19:12'),
 (102,1,'Lucas Ferreira','lucas.ferreira@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1992-07-02','Brasil','PR','Curitiba','Av. Sete de Setembro, 3870 - Batel','2026-08-22 21:40'),
 (103,1,'Mariana Costa','mariana.costa@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1999-11-21','Brasil','PR','São José dos Pinhais','Rua Joinville, 455 - Centro','2026-08-25 08:03'),
 (104,1,'Rafael Mendes','rafael.mendes@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1988-01-09','Brasil','PR','Curitiba','Rua Mateus Leme, 2011 - Centro Cívico','2026-08-30 13:27'),
 (105,1,'Juliana Alves','juliana.alves@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1994-05-30','Brasil','PR','Pinhais','Rua Jacob Macanhan, 87 - Centro','2026-09-02 18:55'),
 (106,1,'Pedro Henrique Lima','pedro.lima@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','2001-09-12','Brasil','PR','Curitiba','Rua Chile, 1530 - Rebouças','2026-09-03 22:10'),
 (107,1,'Camila Rocha','camila.rocha@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1990-12-03','Brasil','PR','Colombo','Rua XV de Novembro, 320 - Centro','2026-09-10 10:44'),
 (108,1,'Thiago Nascimento','thiago.nascimento@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1985-04-17','Brasil','PR','Curitiba','Rua Fernando Simas, 905 - Bigorrilho','2026-09-12 07:31'),
 (201,2,'Fernanda Oliveira','fernanda.oliveira@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1987-06-25','Brasil','PR','Curitiba','Rua Desembargador Motta, 1702 - Mercês','2026-08-18 09:00'),
 (202,2,'Diego Martins','diego.martins@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1991-02-11','Brasil','PR','Morretes','Rua Almirante Frederico de Oliveira, 66 - Centro','2026-08-18 09:20'),
 (203,2,'Bruno Carvalho','bruno.carvalho@rotasegura.test','$2a$10$k37lVQfvm4.3wW62wO3tOewLBipQy6g0TkxMbtaQ/0lU2WXHQdgAO','1983-10-08','Brasil','PR','Campina Grande do Sul','Rua Vereador Eugênio Burkoski, 140 - Centro','2026-08-19 14:05');

-- 3) Contatos de emergência (telefones somente com dígitos e DDD) ------------------
INSERT INTO "sfrContatoEmergencia" ("idUsuario","nomeContato","telefoneContato","dataCadastro") VALUES
 (101,'Helena Ribeiro (mãe)','41998214477','2026-08-20 19:20'),
 (101,'Gustavo Prado (namorado)','41991037852','2026-08-20 19:21'),
 (102,'Sandra Ferreira (mãe)','41997456120','2026-08-22 21:45'),
 (102,'Rodrigo Ferreira (irmão)','41988302214','2026-08-22 21:46'),
 (103,'Paulo Costa (pai)','41996658031','2026-08-25 08:10'),
 (104,'Beatriz Mendes (esposa)','41999127764','2026-08-30 13:30'),
 (104,'Clube de Montanhismo (secretaria)','4132245090','2026-08-30 13:31'),
 (105,'Marcos Alves (marido)','41987740326','2026-09-02 19:00'),
 (106,'Regina Lima (mãe)','41995213389','2026-09-03 22:15'),
 (107,'Fábio Rocha (irmão)','41992876541','2026-09-10 10:50'),
 (108,'Luciana Nascimento (esposa)','41998543210','2026-09-12 07:35'),
 (108,'Otávio Nascimento (pai)','41984417726','2026-09-12 07:36');

-- 4) Equipes de resgate (voluntárias, fictícias) -----------------------------------
INSERT INTO "sfrEquipeResgate" ("idEquipe","idUsuarioLider","identificacaoEquipe","dataCadastro") VALUES
 (1, 5,   'Equipe Alfa - Serra do Mar', '2026-08-18 10:00'),
 (2, 201, 'Equipe Bravo - Pico Paraná', '2026-08-18 10:30');

INSERT INTO "sfrMembroEquipe" ("idEquipe","idUsuario","statusMembro","dataCadastro") VALUES
 (1, 5,   'APRO', '2026-08-18 10:00'),
 (1, 202, 'APRO', '2026-08-18 11:00'),
 (1, 203, 'APRO', '2026-08-19 15:00'),
 (2, 201, 'APRO', '2026-08-18 10:30'),
 (2, 106, 'PEND', '2026-11-20 20:14');

-- 5) Atividades ----------------------------------------------------------------------
-- (id, usuário, trilha, início, duração em minutos, acampamento, participantes, menores, idades, status)
CREATE TEMP TABLE _atv (id bigint, usu bigint, trilha text, ini timestamp, dur int, acamp boolean, part int, menores boolean, idades text, st text);
INSERT INTO _atv VALUES
 (1001,101,'Morro do Anhangava', '2026-09-06 07:30', 175, false,2,false,NULL,'FINA'),
 (1002,102,'Conjunto Marumbi',   '2026-09-13 06:00', 505, false,3,false,NULL,'FINA'),
 (1003,104,'Pico Paraná',        '2026-09-19 05:30',1650, true, 2,false,NULL,'FINA'),
 (1004,103,'Morro do Anhangava', '2026-09-27 08:10', 160, false,1,false,NULL,'FINA'),
 (1005,105,'Caminho do Itupava', '2026-10-04 07:00', 330, false,4,true,'12, 14','FINA'),
 (1006,106,'Morro do Canal',     '2026-10-05 06:45', 215, false,2,false,NULL,'FINA'),
 (1007,104,'Pico Paraná',        '2026-10-11 05:00', 700, false,2,false,NULL,'FINA'),
 (1008,107,'Salto dos Macacos',  '2026-10-12 09:00', 240, false,3,false,NULL,'FINA'),
 (1009,108,'Pico Itapiroca',     '2026-10-18 06:30', 380, false,2,false,NULL,'FINA'),
 (1010,101,'Conjunto Marumbi',   '2026-10-25 05:45', 470, false,2,false,NULL,'FINA'),
 (1011,102,'Pico Caratuva',      '2026-11-01 06:00', 420, false,2,false,NULL,'FINA'),
 (1012,103,'Morro do Canal',     '2026-11-01 07:20', 230, false,2,false,NULL,'FINA'),
 (1013,105,'Morro do Anhangava', '2026-11-08 07:00', 185, false,1,false,NULL,'FINA'),
 (1014,106,'Pico Paraná',        '2026-11-14 04:50',1580, true, 3,false,NULL,'FINA'),
 (1015,108,'Caminho do Itupava', '2026-11-15 06:30', 345, false,2,false,NULL,'FINA'),
 (1016,107,'Conjunto Marumbi',   '2026-11-21 06:10', 520, false,2,false,NULL,'FINA'),
 (1017,102,'Pico Itapiroca',     '2026-11-26 07:10', 212, false,1,false,NULL,'INCD');  -- em andamento, com SOS ativo

INSERT INTO "sfrAtividade" ("idAtividade","idUsuario","trilhaRegiao","horarioInicio","previsaoRetorno","possuiAcampamento","quantidadeParticipantes","presencaMenores","idadesMenores","statusAtividade","horarioFim","dataCadastro","dataAlteracao")
SELECT id, usu, trilha, ini,
       ini + make_interval(mins => CASE WHEN acamp THEN 1800 ELSE (dur * 1.15)::int + 30 END),
       acamp, part, menores, idades, st,
       CASE WHEN st = 'FINA' THEN ini + make_interval(mins => dur) END,
       ini - interval '14 hours',
       CASE WHEN st = 'FINA' THEN ini + make_interval(mins => dur) ELSE ini END
  FROM _atv;

-- 6) Trajeto GPS: pontos interpolados do início da trilha até o ponto final ---------
CREATE TEMP TABLE _trilha (trilha text, lat0 float8, lon0 float8, lat1 float8, lon1 float8);
INSERT INTO _trilha VALUES
 ('Pico Paraná',        -25.2232,-48.8236, -25.2525,-48.8113),
 ('Conjunto Marumbi',   -25.4436,-48.9311, -25.4468,-48.9193),
 ('Morro do Anhangava', -25.3822,-49.0128, -25.3896,-49.0058),
 ('Caminho do Itupava', -25.4054,-49.0587, -25.4420,-48.9650),
 ('Morro do Canal',     -25.4972,-48.9878, -25.5089,-48.9737),
 ('Pico Itapiroca',     -25.2232,-48.8236, -25.2410,-48.8250),
 ('Pico Caratuva',      -25.2232,-48.8236, -25.2385,-48.8317),
 ('Salto dos Macacos',  -25.3955,-48.8565, -25.4060,-48.8840);

-- Ida até o ponto final na primeira metade do tempo e volta na segunda (trilhas de bate-volta);
-- pequena oscilação lateral para o traçado não ficar uma reta.
INSERT INTO "sfrLocalizacaoGps" ("idAtividade","latitude","longitude","dataHoraRegistro","sincronizado","dataCadastro")
SELECT a.id,
       t.lat0 + (t.lat1 - t.lat0) * f + 0.0009 * sin(g * 1.7),
       t.lon0 + (t.lon1 - t.lon0) * f + 0.0009 * cos(g * 1.3),
       a.ini + make_interval(mins => (a.dur * g / 24.0)::int),
       true,
       a.ini + make_interval(mins => (a.dur * g / 24.0)::int)
  FROM _atv a
  JOIN _trilha t ON t.trilha = a.trilha
  CROSS JOIN LATERAL generate_series(0, 24) g
  CROSS JOIN LATERAL (SELECT CASE WHEN g <= 12 THEN g / 12.0 ELSE (24 - g) / 12.0 END AS f) ff
 WHERE a.st = 'FINA' AND a.id <> 1007;

-- Atividade 1007 (SOS em outubro): trajeto até o ponto do acidente
INSERT INTO "sfrLocalizacaoGps" ("idAtividade","latitude","longitude","dataHoraRegistro","sincronizado","dataCadastro")
SELECT 1007, -25.2232 + (-25.2440 + 25.2232) * g / 10.0, -48.8236 + (-48.8170 + 48.8236) * g / 10.0,
       timestamp '2026-10-11 05:00' + make_interval(mins => g * 38), true, timestamp '2026-10-11 05:00' + make_interval(mins => g * 38)
  FROM generate_series(0, 10) g;

-- Atividade 1017 (em andamento hoje): trajeto até a bifurcação Itapiroca/Caratuva
INSERT INTO "sfrLocalizacaoGps" ("idAtividade","latitude","longitude","dataHoraRegistro","sincronizado","dataCadastro")
SELECT 1017, -25.2232 + (-25.2368 + 25.2232) * g / 12.0, -48.8236 + (-48.8262 + 48.8236) * g / 12.0 + 0.0006 * sin(g),
       timestamp '2026-11-26 07:10' + make_interval(mins => g * 17), true, timestamp '2026-11-26 07:10' + make_interval(mins => g * 17)
  FROM generate_series(0, 12) g;

-- 7) Ocorrências de emergência --------------------------------------------------------
INSERT INTO "sfrOcorrenciaEmergencia" ("idOcorrencia","idAtividade","idUsuarioResponsavel","dataHoraAcionamento","latitudeEmergencia","longitudeEmergencia","statusOcorrencia","observacoes","dataCadastro","dataAlteracao") VALUES
 (501,1007,5,  '2026-10-11 11:20',-25.2440,-48.8170,'ENCE','Entorse no tornozelo na descida do A2. Vítima localizada pela Equipe Alfa e acompanhada até a Fazenda Pico Paraná.','2026-10-11 11:20','2026-10-11 16:40'),
 (502,1012,201,'2026-11-01 09:35',-25.5050,-48.9790,'ENCE','Queda em trecho de rocha molhada, com escoriações leves. Acompanhada pela Equipe Bravo até a base da trilha.','2026-11-01 09:35','2026-11-01 11:10'),
 (503,1017,5,  '2026-11-26 10:42',-25.2368,-48.8262,'BUSC','Sem resposta após o acionamento. Última posição próxima à bifurcação Itapiroca/Caratuva; neblina forte no local.','2026-11-26 10:42','2026-11-26 11:05');

-- 8) Setores de busca (grade de 100 x 100 m ancorada no ponto do SOS) ----------------
INSERT INTO "sfrSetorBusca" ("idOcorrencia","idEquipe","linha","coluna","statusSetor","dataCadastro","dataAlteracao") VALUES
 (501,1, 0, 0,'VERI','2026-10-11 12:05','2026-10-11 12:50'),
 (501,1, 0, 1,'VERI','2026-10-11 12:07','2026-10-11 13:15'),
 (501,2,-1, 0,'VERI','2026-10-11 12:10','2026-10-11 13:40'),
 (501,1, 1, 1,'VERI','2026-10-11 12:55','2026-10-11 14:05'),
 (502,2, 0, 0,'VERI','2026-11-01 10:00','2026-11-01 10:25'),
 (502,2, 1, 0,'VERI','2026-11-01 10:02','2026-11-01 10:48'),
 (503,1, 0, 0,'VERI','2026-11-26 11:05','2026-11-26 11:40'),
 (503,1, 0, 1,'VERI','2026-11-26 11:08','2026-11-26 12:02'),
 (503,1,-1, 0,'BUSC','2026-11-26 11:45',NULL),
 (503,2, 1, 0,'BUSC','2026-11-26 11:50',NULL),
 (503,NULL,0,-1,'NAOV','2026-11-26 12:05',NULL),
 (503,NULL,-1,1,'NAOV','2026-11-26 12:06',NULL);

-- 9) Pontos colaborativos ---------------------------------------------------------------
INSERT INTO "sfrPontoColaborativo" ("idUsuario","tipoPonto","descricao","latitude","longitude","dataRegistro","statusAtivo","dataCadastro") VALUES
 (104,'AGUA','Bica de água limpa logo antes do acampamento A1',            -25.2330,-48.8180,'2026-09-19 08:40',true, '2026-09-19 08:40'),
 (104,'ABRG','Área de acampamento A2, espaço para cerca de 6 barracas',      -25.2470,-48.8125,'2026-09-19 15:10',true, '2026-09-19 15:10'),
 (106,'PERG','Trecho exposto com grampos; rocha escorregadia quando molhada',-25.2505,-48.8118,'2026-11-14 10:22',true, '2026-11-14 10:22'),
 (102,'AGUA','Riacho ao lado da trilha, água corrente o ano todo',          -25.4450,-48.9260,'2026-09-13 08:15',true, '2026-09-13 08:15'),
 (101,'PERG','Corrente de apoio solta no trecho final do Olimpo',           -25.4462,-48.9205,'2026-10-25 09:50',true, '2026-10-25 09:50'),
 (105,'DESM','Deslizamento após as chuvas de outubro; passagem estreita',    -25.4235,-49.0080,'2026-10-04 09:30',true, '2026-10-04 09:30'),
 (108,'CACH','Cachoeira com poço raso, boa para pausa',                     -25.4380,-48.9900,'2026-11-15 10:05',true, '2026-11-15 10:05'),
 (107,'CACH','Salto dos Macacos: poço fundo, cuidado com a correnteza',     -25.4058,-48.8835,'2026-10-12 11:00',true, '2026-10-12 11:00'),
 (108,'ALTC','Desvio sinalizado com fitas: trilha original interditada',     -25.2380,-48.8240,'2026-10-18 08:10',true, '2026-10-18 08:10'),
 (103,'BLOQ','Árvore caída bloqueando a trilha (já removida)',              -25.3860,-49.0090,'2026-09-27 08:45',false,'2026-09-27 08:45'),
 (101,'ABRG','Rocha no cume que protege do vento, bom ponto de descanso',   -25.3893,-49.0060,'2026-09-06 09:05',true, '2026-09-06 09:05'),
 (102,'AGUA','Última água confiável antes do cume',                        -25.2330,-48.8290,'2026-11-01 08:30',true, '2026-11-01 08:30'),
 (106,'PERG','Bifurcação mal sinalizada; seguir as fitas amarelas',         -25.5030,-48.9810,'2026-10-05 07:40',true, '2026-10-05 07:40');

-- 10) Ajuste das sequências ---------------------------------------------------------------
SELECT setval('"sfrUsuario_idUsuario_seq"',                 (SELECT max("idUsuario") FROM "sfrUsuario"));
SELECT setval('"sfrAtividade_idAtividade_seq"',             (SELECT max("idAtividade") FROM "sfrAtividade"));
SELECT setval('"sfrOcorrenciaEmergencia_idOcorrencia_seq"', (SELECT max("idOcorrencia") FROM "sfrOcorrenciaEmergencia"));
SELECT setval('"sfrEquipeResgate_idEquipe_seq"',            (SELECT max("idEquipe") FROM "sfrEquipeResgate"));

COMMIT;
