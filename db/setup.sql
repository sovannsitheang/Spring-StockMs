-- Run ONCE while connected to the "template1" database (it always exists).
-- In IntelliJ: open a Query Console on template1, run each statement on its own.
-- "already exists" errors are harmless: it means that step was already done.

-- 1) Restore the default maintenance database so a "postgres" data source works
CREATE DATABASE postgres;

-- 2) Create the application database used by application.properties
CREATE DATABASE m2_stockms_db;

-- After this, change the IntelliJ data source Database field to "postgres"
-- (URL: jdbc:postgresql://localhost:5432/postgres), Test Connection, OK.
-- Spring Boot connects to m2_stockms_db and creates the m2_* tables itself.
