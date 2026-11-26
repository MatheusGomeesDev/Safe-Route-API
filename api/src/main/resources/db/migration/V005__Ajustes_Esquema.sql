-- Horário real de término da atividade (preenchido ao finalizar, UC12).
ALTER TABLE "sfrAtividade"
    ADD COLUMN IF NOT EXISTS "horarioFim" TIMESTAMP;

-- Novo membro de equipe entra como pendente e só passa a APRO quando o líder aprova.
ALTER TABLE "sfrMembroEquipe"
    ALTER COLUMN "statusMembro" SET DEFAULT 'PEND';
