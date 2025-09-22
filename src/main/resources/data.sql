INSERT INTO role(name) VALUES ('USER') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO role(name) VALUES ('ADMIN') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO role(name) VALUES ('PROFESSOR') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO role(name) VALUES ('RECTOR') ON DUPLICATE KEY UPDATE name=name;

INSERT INTO subject(nombre) VALUES ('Matemáticas') ON DUPLICATE KEY UPDATE nombre=nombre;
INSERT INTO subject(nombre) VALUES ('Lenguaje') ON DUPLICATE KEY UPDATE nombre=nombre;
INSERT INTO subject(nombre) VALUES ('Ciencias') ON DUPLICATE KEY UPDATE nombre=nombre;
