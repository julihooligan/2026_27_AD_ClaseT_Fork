-- Tablas de la academia (Demo 2.5.1)
CREATE TABLE IF NOT EXISTS lenguajes (
    id_lenguaje INT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(50) NOT NULL UNIQUE,
    dificultad  ENUM('Baja', 'Media', 'Alta') NOT NULL
);

CREATE TABLE IF NOT EXISTS alumnos (
    id_alumno INT AUTO_INCREMENT PRIMARY KEY,
    nombre    VARCHAR(60) NOT NULL,
    email     VARCHAR(80) NOT NULL UNIQUE,
    ciclo     VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS clases (
    id_clase     INT AUTO_INCREMENT PRIMARY KEY,
    id_alumno    INT NOT NULL,
    id_lenguaje  INT NOT NULL,
    profesor     VARCHAR(50) NOT NULL,
    fecha_inicio DATE NOT NULL,
    FOREIGN KEY (id_alumno)   REFERENCES alumnos(id_alumno),
    FOREIGN KEY (id_lenguaje) REFERENCES lenguajes(id_lenguaje)
);
