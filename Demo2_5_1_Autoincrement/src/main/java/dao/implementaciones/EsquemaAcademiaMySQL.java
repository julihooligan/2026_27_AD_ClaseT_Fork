package dao.implementaciones;

import conexion.ConexionBD;
import dao.DAOException;

import java.nio.file.StandardOpenOption;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class EsquemaAcademiaMySQL {
    // Definimos las sentencias SQL para crear las 3 tablas

    private static final String SQL_CREAR_LENGUAJES = """
            CREATE TABLE IF NOT EXISTS lenguajes (
                id_lenguaje INT AUTO_INCREMENT PRIMARY KEY,
                nombre      VARCHAR(50) NOT NULL UNIQUE,
                dificultad  ENUM('Baja', 'Media', 'Alta') NOT NULL
            );
            """;

    private static final String SQL_CREAR_ALUMNOS = """
            CREATE TABLE IF NOT EXISTS alumnos (
                id_alumno INT AUTO_INCREMENT PRIMARY KEY,
                nombre    VARCHAR(60) NOT NULL,
                email     VARCHAR(80) NOT NULL UNIQUE,
                ciclo     VARCHAR(10) NOT NULL
            );
            """;

    private static final String SQL_CREAR_CLASES = """
            CREATE TABLE IF NOT EXISTS clases (
                id_clase     INT AUTO_INCREMENT PRIMARY KEY,
                id_alumno    INT NOT NULL,
                id_lenguaje  INT NOT NULL,
                profesor     VARCHAR(50) NOT NULL,
                fecha_inicio DATE NOT NULL,
                FOREIGN KEY (id_alumno)   REFERENCES alumnos(id_alumno),
                FOREIGN KEY (id_lenguaje) REFERENCES lenguajes(id_lenguaje)
            );
            """;
    // Creamos un atributo de tipo ConexionBD
    private final ConexionBD conexionBD;

    // Creamos el constructor inicializando el atributo
    public EsquemaAcademiaMySQL(ConexionBD conexionBD){
        this.conexionBD = conexionBD;
    }

    // Creamos metodo crearTablas()
    public void crearTablas() throws DAOException {
        try (Connection conn = conexionBD.obtenerConexion();
        Statement st = conn.createStatement();
        ){
            st.executeUpdate(SQL_CREAR_LENGUAJES);
            st.executeUpdate(SQL_CREAR_ALUMNOS);
            st.executeUpdate(SQL_CREAR_CLASES);
        } catch (SQLException e) {
            throw new DAOException("Error al crear tablas", e);
        }
    }
}
