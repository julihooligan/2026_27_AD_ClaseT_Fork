package app;

import conexion.ConexionBD;
import dao.DAOException;
import dao.SocioDAO;
import dao.implementaciones.LibroDAOImplMySQL;
import dao.implementaciones.SocioDAOImplMySQL;
import modelo.Libro;
import modelo.Socio;

import java.nio.file.Path;

public class Principal {
    public static void main(String[] args) {
        // 1. Creamos objeto ConexionBD
        Path ruta = Path.of("db.properties");

        // 2. Creamos objeto implementacion de Libro
        try {
            ConexionBD cbd = new ConexionBD(ruta);
            LibroDAOImplMySQL libroDAO = new LibroDAOImplMySQL(cbd);
            SocioDAO socioDAO = new SocioDAOImplMySQL(cbd);

            libroDAO.eliminar("RF1234");
            libroDAO.eliminar("RF5678");

            // 3. Insertar dos libros
            libroDAO.insertar(new Libro("RF1234", "LaHistoriadePEPE", 2022));
            libroDAO.insertar(new Libro("RF5678", "LaHistoriadeERIK", 2026));

            // 4. Buscar un libro por isbn (que exista)
            System.out.println(libroDAO.buscarPorIsbn("RF1234"));

            // 5. Actualizar un libro que exista y otro que no exista
            libroDAO.actualizar(new Libro("RF1234", "LaHistoriadePEPE", 2021));
            System.out.println(libroDAO.buscarPorIsbn("RF1234"));

            libroDAO.actualizar(new Libro("RF123", "LaHistoriadeNADIE", 2020));

            // 6. Eliminar un libro
            libroDAO.eliminar("RF1234");
            // 7. Intentar eliminarlo otra vez
            libroDAO.eliminar("RF1234");

            // 8. Buscar si existe el libro eliminado
            System.out.println(libroDAO.buscarPorIsbn("RF1234"));

            socioDAO.eliminar(1);
            socioDAO.eliminar(2);

            // 9. Insertar dos socios

            socioDAO.insertar(new Socio(1, "Erik", "eriksiemprepierde@bobolon.com"));
            socioDAO.insertar(new Socio(2, "Pepe", "pepesiempregana@campeon.com"));

            // 10. Buscar socio por ID

            System.out.println(socioDAO.buscarPorId(1));

            // 11. Actualizar socio ID

            socioDAO.actualizar(new Socio(1, "Erik", "erikesdemasiadolistillo@superdotado.es"));
            System.out.println(socioDAO.buscarPorId(1));

            // 12. Eliminar socio por ID

            socioDAO.eliminar(2);

        } catch (DAOException e) {
            throw new RuntimeException(e);
        }

    }
}
