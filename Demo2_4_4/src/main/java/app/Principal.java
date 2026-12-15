package app;

import conexion.ConexionBD;
import dao.DAO;
import dao.DAOException;
import dao.LibroDAO;
import dao.SocioDAO;
import dao.implementaciones.LibroDAOImplMySQL;
import dao.implementaciones.SocioDAOImplMySQL;
import modelo.Libro;
import modelo.Socio;

import java.nio.file.Path;
import java.sql.SQLException;

public class Principal {
    public static void main(String[] args) {
        try {
            // 1. Creamos objeto ConexionBD
            ConexionBD conexionBD = new ConexionBD(Path.of("db.properties"));
            // 2. Creamos objeto implementación de Libro
            LibroDAO libroDAO = new LibroDAOImplMySQL(conexionBD);
//            // 3. Insertar 2 libros
//            libroDAO.insertar(new Libro("ssssss", "El Quijote", 1605));
//            libroDAO.insertar(new Libro("657867848", "El señor de los anillos", 1955));
//            // 4. Buscar un libro por isbn (que exista)
//            System.out.println("Existe?" + libroDAO.buscar("ssssss"));
//
//            // 5. Actualizar un libro que exista y otro que no exista
//            System.out.println("¿Actualizado? " + libroDAO.actualizar(
//                    new Libro("657867847", "Título nuevo", 2000)
//            ));
//            // 6. Eliminar un libro
//            System.out.println("¿Eliminado? " + libroDAO.eliminar("ssssss"));
//            // 7. Intentar eliminarlo otra vez
//            System.out.println("¿Eliminado otra vez? " + libroDAO.eliminar("ssssss"));
//            // 8. Buscar si existe el libro eliminado
//            System.out.println("¿Existe todavía? " + (libroDAO.buscar("ssssss") != null));
            // PRUEBA DE LA CLASE SOCIO
            SocioDAO socioDAO = new SocioDAOImplMySQL(conexionBD);
//            // 9. Insertar dos socios
//            socioDAO.insertar(new Socio(1, "Juan Pérez", "juan.perez@example.com"));
//            socioDAO.insertar(new Socio(2, "Erik Pierde", "erik@pierde.com"));
//            // 10. Buscar socio por ID
//            System.out.println("Encontrado: " + socioDAO.buscar(1));
//            // 11. Actualizar socio id
//            System.out.println("¿Actualizado? " + socioDAO.actualizar(new Socio(1, "Juan Pérez (actualizado)",
//                    "juan.perez.actualizado@example.com")));
//            // 12. Eliminar socio por id
//            System.out.println("¿Eliminado? " + socioDAO.eliminar(1));

            // Prueba genéricos (DAO<T, ID>)
            System.out.println("Prueba genérica");
            probar(libroDAO, new Libro("123456789", "Los juegos del hambre", 1975), "123456789");
            probar(socioDAO, new Socio(100, "Erik Pierde", "erik@pierde.com"), 100);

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


    private static <T, ID> void probar(DAO<T, ID> dao, T entidad, ID id) throws DAOException {
        dao.insertar(entidad);
        System.out.println("Buscar:  " + dao.buscar(id));
        System.out.println("Eliminar: " + dao.eliminar(id));
        System.out.println("Buscar tras eliminar: " + dao.buscar(id));
    }
} // Fin de la clase
