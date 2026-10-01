CREATE TABLE IF NOT EXISTS "sfrPerfil" (
    "idPerfil" BIGSERIAL PRIMARY KEY,
    "nomePerfil" VARCHAR(10) NOT NULL UNIQUE, 
    "descricao" VARCHAR(255),
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS "sfrUsuario" (
    "idUsuario" BIGSERIAL PRIMARY KEY,
    "idPerfil" BIGINT NOT NULL,
    "nome" VARCHAR(150) NOT NULL,
    "emailLogin" VARCHAR(150) NOT NULL UNIQUE,
    "senha" VARCHAR(255) NOT NULL,
    "dataNascimento" DATE,
    "pais" VARCHAR(100),
    "estado" VARCHAR(100),
    "cidade" VARCHAR(100),
    "endereco" VARCHAR(255),
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkUsuarioPerfil" FOREIGN KEY ("idPerfil") REFERENCES "sfrPerfil" ("idPerfil")
);

CREATE TABLE IF NOT EXISTS "sfrContatoEmergencia" (
    "idContato" BIGSERIAL PRIMARY KEY,
    "idUsuario" BIGINT NOT NULL,
    "nomeContato" VARCHAR(150) NOT NULL,
    "telefoneContato" VARCHAR(30) NOT NULL,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkContatoUsuario" FOREIGN KEY ("idUsuario") REFERENCES "sfrUsuario" ("idUsuario")
);

CREATE TABLE IF NOT EXISTS "sfrAtividade" (
    "idAtividade" BIGSERIAL PRIMARY KEY,
    "idUsuario" BIGINT NOT NULL,
    "trilhaRegiao" VARCHAR(200) NOT NULL,
    "horarioInicio" TIMESTAMP NOT NULL,
    "previsaoRetorno" TIMESTAMP NOT NULL,
    "possuiAcampamento" BOOLEAN NOT NULL DEFAULT FALSE,
    "quantidadeParticipantes" INTEGER NOT NULL DEFAULT 1,
    "presencaMenores" BOOLEAN NOT NULL DEFAULT FALSE,
    "idadesMenores" VARCHAR(100),
    "statusAtividade" VARCHAR(4) NOT NULL,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkAtividadeUsuario" FOREIGN KEY ("idUsuario") REFERENCES "sfrUsuario" ("idUsuario")
);

CREATE TABLE IF NOT EXISTS "sfrLocalizacaoGps" (
    "idLocalizacao" BIGSERIAL PRIMARY KEY,
    "idAtividade" BIGINT NOT NULL,
    "latitude" DOUBLE PRECISION NOT NULL,
    "longitude" DOUBLE PRECISION NOT NULL,
    "dataHoraRegistro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "sincronizado" BOOLEAN NOT NULL DEFAULT TRUE,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkLocalizacaoAtividade" FOREIGN KEY ("idAtividade") REFERENCES "sfrAtividade" ("idAtividade")
);

CREATE TABLE IF NOT EXISTS "sfrPontoColaborativo" (
    "idPonto" BIGSERIAL PRIMARY KEY,
    "idUsuario" BIGINT NOT NULL,
    "tipoPonto" VARCHAR(4) NOT NULL, 
    "descricao" VARCHAR(255),
    "latitude" DOUBLE PRECISION NOT NULL,
    "longitude" DOUBLE PRECISION NOT NULL,
    "dataRegistro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "statusAtivo" BOOLEAN NOT NULL DEFAULT TRUE,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkPontoUsuario" FOREIGN KEY ("idUsuario") REFERENCES "sfrUsuario" ("idUsuario")
);

CREATE TABLE IF NOT EXISTS "sfrOcorrenciaEmergencia" (
    "idOcorrencia" BIGSERIAL PRIMARY KEY,
    "idAtividade" BIGINT NOT NULL,
    "idUsuarioResponsavel" BIGINT,
    "dataHoraAcionamento" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "latitudeEmergencia" DOUBLE PRECISION NOT NULL,
    "longitudeEmergencia" DOUBLE PRECISION NOT NULL,
    "statusOcorrencia" VARCHAR(4) NOT NULL, 
    "observacoes" TEXT,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkOcorrenciaAtividade" FOREIGN KEY ("idAtividade") REFERENCES "sfrAtividade" ("idAtividade"),
    CONSTRAINT "fkOcorrenciaUsuarioResp" FOREIGN KEY ("idUsuarioResponsavel") REFERENCES "sfrUsuario" ("idUsuario")
);

CREATE TABLE IF NOT EXISTS "sfrEquipeResgate" (
    "idEquipe" BIGSERIAL PRIMARY KEY,
    "idUsuarioLider" BIGINT,
    "identificacaoEquipe" VARCHAR(100) NOT NULL,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkEquipeLider" FOREIGN KEY ("idUsuarioLider") REFERENCES "sfrUsuario" ("idUsuario")
);

CREATE TABLE IF NOT EXISTS "sfrMembroEquipe" (
    "idMembro" BIGSERIAL PRIMARY KEY,
    "idEquipe" BIGINT NOT NULL,
    "idUsuario" BIGINT NOT NULL,
    "dataCadastro" TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "dataAlteracao" TIMESTAMP,
    "flExclusao" BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT "fkMembroEquipe" FOREIGN KEY ("idEquipe") REFERENCES "sfrEquipeResgate" ("idEquipe"),
    CONSTRAINT "fkMembroUsuario" FOREIGN KEY ("idUsuario") REFERENCES "sfrUsuario" ("idUsuario"),
    CONSTRAINT "ukMembroEquipeUsuario" UNIQUE ("idEquipe", "idUsuario")
);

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