CREATE INDEX IF NOT EXISTS "idxLocalizacaoAtividadeDataHora"
    ON "sfrLocalizacaoGps" ("idAtividade", "dataHoraRegistro");

CREATE INDEX IF NOT EXISTS "idxAtividadeUsuario"
    ON "sfrAtividade" ("idUsuario");

CREATE INDEX IF NOT EXISTS "idxMembroEquipeUsuario"
    ON "sfrMembroEquipe" ("idUsuario");
