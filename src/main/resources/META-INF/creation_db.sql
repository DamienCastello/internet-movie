-- ===========================================
--  Internet Movie DataBase - Modèle physique
-- ===========================================

DROP DATABASE IF EXISTS internet_movie;
CREATE DATABASE internet_movie CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE internet_movie;

-- -----------------
--  Créations tables
-- -----------------
CREATE TABLE LANGUE (
  ID  INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE PAYS (
  ID  INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE GENRE (
  ID  INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE LIEU_NAISSANCE (
  ID   INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  lieu VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE LIEU_TOURNAGE (
  ID        INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  ville     VARCHAR(255),
  etat_dept VARCHAR(255),
  pays      VARCHAR(255)
);

CREATE TABLE FILM (
  ID               VARCHAR(255) NOT NULL PRIMARY KEY,
  nom              VARCHAR(255) NOT NULL,
  rating           DECIMAL(3,1),                       -- nullable : films sans note
  plot             VARCHAR(500),                       -- nullable : films sans synopsis
  annee_sortie     INT NOT NULL,
  Langue_id        INT,                                -- nullable : films sans langue
  Pays_id          INT,                                -- nullable : films sans pays
  Lieu_tournage_id INT                                 -- nullable : films sans lieu de tournage
);

CREATE TABLE PERSONNE (
  ID                VARCHAR(255) NOT NULL PRIMARY KEY,
  identite          VARCHAR(255) NOT NULL,
  date_naissance    DATE,                              -- nullable : personnes sans date
  Lieu_naissance_id INT                                -- nullable : personnes sans lieu
);

CREATE TABLE ROLE (
  ID          INT NOT NULL PRIMARY KEY AUTO_INCREMENT,
  nom         VARCHAR(255),
  principal   TINYINT(1) NOT NULL,
  Film_id     VARCHAR(255) NOT NULL,
  Personne_id VARCHAR(255) NOT NULL,
  UNIQUE (Film_id, Personne_id)
);

-- --------------------
--  Tables de jointure
-- --------------------
CREATE TABLE FILM_REALISATEUR (
  Film_id     VARCHAR(255) NOT NULL,
  Personne_id VARCHAR(255) NOT NULL,
  PRIMARY KEY (Film_id, Personne_id)
);

CREATE TABLE GENRE_FILM (
  Film_id  VARCHAR(255) NOT NULL,
  Genre_id INT NOT NULL,
  PRIMARY KEY (Film_id, Genre_id)
);

-- --------------------------------
--  Contraintes de clés étrangères
-- --------------------------------
ALTER TABLE FILM ADD CONSTRAINT FK_FILM_LANGUE        FOREIGN KEY (Langue_id)        REFERENCES LANGUE(ID);
ALTER TABLE FILM ADD CONSTRAINT FK_FILM_PAYS          FOREIGN KEY (Pays_id)          REFERENCES PAYS(ID);
ALTER TABLE FILM ADD CONSTRAINT FK_FILM_LIEU_TOURNAGE FOREIGN KEY (Lieu_tournage_id) REFERENCES LIEU_TOURNAGE(ID);

ALTER TABLE ROLE ADD CONSTRAINT FK_ROLE_FILM     FOREIGN KEY (Film_id)     REFERENCES FILM(ID);
ALTER TABLE ROLE ADD CONSTRAINT FK_ROLE_PERSONNE FOREIGN KEY (Personne_id) REFERENCES PERSONNE(ID);

ALTER TABLE FILM_REALISATEUR ADD CONSTRAINT FK_FILM_REALISATEUR_FILM     FOREIGN KEY (Film_id)     REFERENCES FILM(ID);
ALTER TABLE FILM_REALISATEUR ADD CONSTRAINT FK_FILM_REALISATEUR_PERSONNE FOREIGN KEY (Personne_id) REFERENCES PERSONNE(ID);

ALTER TABLE GENRE_FILM ADD CONSTRAINT FK_GENRE_FILM_FILM  FOREIGN KEY (Film_id)  REFERENCES FILM(ID);
ALTER TABLE GENRE_FILM ADD CONSTRAINT FK_GENRE_FILM_GENRE FOREIGN KEY (Genre_id) REFERENCES GENRE(ID);

ALTER TABLE PERSONNE ADD CONSTRAINT FK_PERSONNE_LIEU_NAISSANCE FOREIGN KEY (Lieu_naissance_id) REFERENCES LIEU_NAISSANCE(ID);