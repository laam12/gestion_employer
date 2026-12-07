-- Base de données (à exécuter une fois depuis psql ou pgAdmin)
-- CREATE DATABASE cabinet_avocats;

CREATE TABLE IF NOT EXISTS clients (
    id            BIGSERIAL PRIMARY KEY,
    nom           VARCHAR(255) NOT NULL,
    prenom        VARCHAR(255) NOT NULL,
    email         VARCHAR(255) NOT NULL,
    telephone     VARCHAR(50),
    adresse       VARCHAR(500),
    date_creation TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
