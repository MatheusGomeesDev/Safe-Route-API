DROP TABLE IF EXISTS "sfrSetorBusca";

CREATE TABLE IF NOT EXISTS "sfrSetorBusca" (
    "idSetor" BIGSERIAL PRIMARY KEY,
    "idOcorrencia" BIGINT NOT NULL,
    "idEquipe" BIGINT,
    "linha" INTEGER NOT NULL,
    "coluna" INTEGER NOT NULL,
    "statusSetor" VARCHAR(4) NOT NULL,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkSetorOcorrencia" FOREIGN KEY ("idOcorrencia") REFERENCES "sfrOcorrenciaEmergencia" ("idOcorrencia"),
    CONSTRAINT "fkSetorEquipe" FOREIGN KEY ("idEquipe") REFERENCES "sfrEquipeResgate" ("idEquipe"),
    CONSTRAINT "ukSetorOcorrenciaCelula" UNIQUE ("idOcorrencia", "linha", "coluna")
);
