-- SOLO para la base de prácticas academia_db: borra todo y vuelve a cargar los datos.
-- No usamos TRUNCATE: MySQL no lo permite en tablas referenciadas por claves foráneas.
DELETE FROM clases;
DELETE FROM alumnos;
DELETE FROM lenguajes;
ALTER TABLE clases    AUTO_INCREMENT = 1;
ALTER TABLE alumnos   AUTO_INCREMENT = 1;
ALTER TABLE lenguajes AUTO_INCREMENT = 1;

INSERT INTO lenguajes (nombre, dificultad) VALUES
    ('Java', 'Alta'), ('HTML', 'Baja'), ('SQL', 'Media'), ('Python', 'Media');

INSERT INTO alumnos (nombre, email, ciclo) VALUES
    ('Ana García', 'ana@email.com', 'DAM'),
    ('Luis Pérez', 'luis@email.com', 'DAW'),
    ('Marta Ruiz', 'marta@email.com', 'DAM');

INSERT INTO clases (id_alumno, id_lenguaje, profesor, fecha_inicio) VALUES
    (1, 1, 'Sr. Martín', '2026-09-01'),
    (2, 3, 'Sra. Díaz',  '2026-09-01'),
    (1, 2, 'Sr. Martín', '2026-10-15'),
    (3, 1, 'Sr. Martín', '2026-09-01');
