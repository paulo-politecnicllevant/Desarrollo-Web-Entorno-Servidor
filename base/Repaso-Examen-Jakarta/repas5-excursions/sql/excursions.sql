-- Crea la base de dades del club des de zero. Per carregar-la, o per tornar a començar, des de la carpeta base:
--   docker compose exec mysql sh -c "mysql -udwes -pdwes < /apps/repas5-excursions/sql/excursions.sql"

SET NAMES utf8mb4;

DROP DATABASE IF EXISTS excursions;
CREATE DATABASE excursions CHARACTER SET utf8mb4;
USE excursions;

CREATE TABLE excursio (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    zona     VARCHAR(50)  NOT NULL,
    dia      DATE         NOT NULL,     -- en Java, LocalDate
    places   INT          NOT NULL,
    inscrits INT          NOT NULL DEFAULT 0
);

INSERT INTO excursio (nom, zona, dia, places, inscrits) VALUES
    ('Puig de Massanella',          'Serra de Tramuntana', '2027-01-16', 20, 20),   -- completa
    ('Talaia Moreia',               'Artà',                '2027-01-30', 15,  4),
    ('Castell de Santueri',         'Felanitx',            '2027-02-13', 25, 10),
    ('Torrent de Pareis',           'Serra de Tramuntana', '2027-02-27', 12, 11),   -- en queda una
    ('Sa Trapa & Cala d''Egos',     'Andratx',             '2027-03-13', 30,  0);
