CREATE TABLE employes (
    id            INT PRIMARY KEY AUTO_INCREMENT,
    nom           VARCHAR(100),
    email         VARCHAR(100),
    departement   VARCHAR(50),
    date_embauche DATE,
    type          ENUM('FIXE', 'HORAIRE'),
    salaire_base  DOUBLE,
    prime_perf    DOUBLE,
    taux_horaire  DOUBLE,
    heures        DOUBLE
);