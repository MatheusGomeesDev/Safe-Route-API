-- Índices para as colunas de FK/filtro mais usadas em queries de alto volume
-- (histórico de GPS, checagem de atividade ativa do usuário e vínculo em equipe).
-- Postgres não cria índice automático para FK, então essas buscas faziam full scan.

CREATE INDEX IF NOT EXISTS "idxLocalizacaoAtividadeDataHora"
    ON "sfrLocalizacaoGps" ("idAtividade", "dataHoraRegistro");

CREATE INDEX IF NOT EXISTS "idxAtividadeUsuario"
    ON "sfrAtividade" ("idUsuario");

CREATE INDEX IF NOT EXISTS "idxMembroEquipeUsuario"
    ON "sfrMembroEquipe" ("idUsuario");
