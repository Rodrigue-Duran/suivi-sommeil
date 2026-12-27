CREATE TABLE utilisateur (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pseudo VARCHAR(50) NOT NULL UNIQUE,
    date_naissance DATE NOT NULL,
    mot_de_passe_hache VARCHAR(255) NOT NULL
);

CREATE TABLE nuit (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_user BIGINT NOT NULL REFERENCES utilisateur(id),
    coucher TIMESTAMP NOT NULL,
    lever TIMESTAMP NOT NULL,
    CHECK (coucher < lever )
);

CREATE UNIQUE INDEX une_nuit_par_jour_et_par_utilisateur
    ON nuit (id_user, (CAST(lever AS DATE)));