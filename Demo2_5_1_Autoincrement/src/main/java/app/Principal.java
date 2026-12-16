package app;

import conexion.ConexionBD;
import dao.AlumnoDAO;
import dao.DAOException;
import dao.implementaciones.AlumnoDAOImpl;
import dao.implementaciones.EsquemaAcademiaMySQL;
import jdk.swing.interop.SwingInterOpUtils;
import modelo.Alumno;

import java.nio.file.Path;
import java.sql.SQLException;

public class Principal {
    public static void main(String[] args) {

        try {
            ConexionBD conexion = new ConexionBD(Path.of("db.properties"));
            EsquemaAcademiaMySQL esquema = new EsquemaAcademiaMySQL(conexion);
            AlumnoDAO alumnoDAO = new AlumnoDAOImpl(conexion);
            // Creamos las tablas
            esquema.crearTablas();
            System.out.println("Tablas creadas");

            // 1.Insertar dos alumnos: el id lo genera MySQL
            Alumno pepe = alumnoDAO.insertar(new Alumno("Pepe Soto", "pepe11@gmail.com", "DAM"));
            Alumno erik = alumnoDAO.insertar(new Alumno("Erik Pierde", "erik11@email.com", "ASIR"));
            System.out.println("Insertado: " + pepe);
            System.out.println("Insertado: " + erik);

            // 2. Buscar por el ID generado
            System.out.println("Encontrado? " + alumnoDAO.buscar(pepe.getId()));
            System.out.println("Encontrado? " + alumnoDAO.buscar(999));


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
