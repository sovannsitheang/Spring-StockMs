#!/usr/bin/env bash
# Idempotent: creates "postgres" and "m2_stockms_db" only if they are missing.
# Usage: PGPASSWORD=Theangsql07 ./db/setup.sh
set -e
for db in postgres m2_stockms_db; do
  psql -U postgres -h localhost -d template1 -tAc "SELECT 1 FROM pg_database WHERE datname='$db'" | grep -q 1 \
    || psql -U postgres -h localhost -d template1 -c "CREATE DATABASE $db"
done
psql -U postgres -h localhost -d template1 -c "\l"
