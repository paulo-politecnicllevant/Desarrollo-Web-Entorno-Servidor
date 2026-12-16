-- Crea la base de dades de la biblioteca des de zero. Per carregar-la, o per tornar a començar, des de la carpeta base:
--   docker compose exec mysql sh -c "mysql -udwes -pdwes < /apps/repas4-biblioteca/sql/biblioteca.sql"

SET NAMES utf8mb4;      -- el client ha d'enviar els accents en UTF-8

DROP DATABASE IF EXISTS biblioteca;
CREATE DATABASE biblioteca CHARACTER SET utf8mb4;
USE biblioteca;

CREATE TABLE llibre (
    id         INT AUTO_INCREMENT PRIMARY KEY,   -- el genera MySQL
    titol      VARCHAR(150) NOT NULL,
    autor      VARCHAR(100) NOT NULL,
    any_edicio INT          NOT NULL,            -- no es diu «any»: ANY és una paraula reservada de SQL
    prestat    BOOLEAN      NOT NULL DEFAULT FALSE
);

INSERT INTO llibre (titol, autor, any_edicio, prestat) VALUES
    ('Llibre de les bèsties',        'Ramon Llull',        1288, FALSE),
    ('Bearn o la sala de les nines', 'Llorenç Villalonga', 1956, TRUE),
    ('Mirall trencat',               'Mercè Rodoreda',     1974, FALSE),
    ('L''auca del senyor Esteve',    'Santiago Rusiñol',   1907, FALSE),
    ('Solitud',                      'Víctor Català',      1905, TRUE),   -- aquests dos només són a MySQL:
    ('Pa negre',                     'Emili Teixidor',     2003, FALSE);  -- així sabreu d'on surten les dades
