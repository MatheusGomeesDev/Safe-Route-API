#!/bin/sh
# Roda só na 1a inicialização do container do Postgres (volume de dados vazio):
# aplica as migrações V001..V00N em ordem e carrega o seed da apresentação.
set -e

for f in /sql/migration/V*.sql; do
  echo "[init] migracao $f"
  psql -v ON_ERROR_STOP=1 -U "$POSTGRES_USER" -d "$POSTGRES_DB" -q -f "$f"
done

if [ "${CARREGAR_SEED:-true}" = "true" ]; then
  echo "[init] seed da apresentacao"
  psql -v ON_ERROR_STOP=1 -U "$POSTGRES_USER" -d "$POSTGRES_DB" -q -f /sql/seed/seed_apresentacao.sql
fi
