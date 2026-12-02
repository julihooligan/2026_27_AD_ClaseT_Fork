package dao.implementaciones;

import conexion.ConexionBD;
import dao.DAOException;
import dao.LibroDAO;
import modelo.Libro;

import java.sql.*;

public class LibroDAOImplMySQL implements LibroDAO {

    private static final String SQL_INSERTAR = "INSERT INTO libros VALUES (?,?,?)";
    private static final String SQL_ACTUALIZAR = "UPDATE libros SET anio = ?, titulo = ? WHERE isbn = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM libros WHERE isbn = ?";
    private static final String SQL_BUSCAR = "SELECT * FROM libros WHERE isbn = ?";

    private final ConexionBD conexionBD;

    public LibroDAOImplMySQL(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    @Override
    public void insertar(Libro libro) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setInt(3, libro.getAnio());

            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DAOException("Ya existe un libro con el ISBN " + libro.getIsbn(), e);
        } catch (SQLException sqle){
            throw new RuntimeException("Error al insertar el libro " + libro.getIsbn(), sqle);
        }
    }

    @Override
    public boolean actualizar(Libro libro) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR))
        {
            ps.setString(3, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setInt(1, libro.getAnio());

            ps.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException("Error al actualizar el libro " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(String isbn) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR))
        {
            ps.setString(1, isbn);

            ps.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException("Error al eliminar el libro " + e.getMessage());
        }
        return false;
    }

    @Override
    public Libro buscarPorIsbn(String isbn) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR))
        {
            ps.setString(1, isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Libro(
                        rs.getString("isbn"),
                        rs.getString("titulo"),
                        rs.getInt("anio")
                );
            }
            return  null;
        } catch (SQLException e){
            throw new RuntimeException("Error al buscar el libro " + e.getMessage());
        }
    }

}
