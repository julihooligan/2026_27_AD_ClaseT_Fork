package app;

import conexion.ConexionBD;
import dao.DAOException;
import dao.implementaciones.EsquemaAcademiaMySQL;

import java.nio.file.Path;
import java.sql.SQLException;

public class Principal {
    public static void main(String[] args) {

        try {
            ConexionBD conexion = new ConexionBD(Path.of("db.properties"));
            EsquemaAcademiaMySQL esquema = new EsquemaAcademiaMySQL(conexion);
            // Creamos las tablas
            esquema.crearTablas();
            System.out.println("Tablas creadas");

        } catch (DAOException e) {
            System.err.println("(Generado en Main). Error al acceder a la base de datos: " + e.getMessage());
            Throwable causa = e.getCause();
            if (causa instanceof SQLException) {
                SQLException sql = (SQLException) causa;
                System.err.println("  Motivo ...... " + sql.getMessage());
                System.err.println("  SQLState .... " + sql.getSQLState());
                System.err.println("  Código ...... " + sql.getErrorCode());
            }
        }

    } // Fin del main

} // Fin de la clase
