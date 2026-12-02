package dao.implementaciones;

import conexion.ConexionBD;
import dao.DAOException;
import dao.SocioDAO;
import modelo.Socio;

import java.sql.*;

public class SocioDAOImplMySQL implements SocioDAO {

    private static final String SQL_INSERTAR = "INSERT INTO socios VALUES (?,?,?)";
    private static final String SQL_ACTUALIZAR = "UPDATE socios SET nombre = ?, email = ? WHERE id_socio = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM socios WHERE id_socio = ?";
    private static final String SQL_BUSCAR = "SELECT * FROM socios WHERE id_socio = ?";

    private final ConexionBD conexionBD;

    public SocioDAOImplMySQL(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    @Override
    public void insertar(Socio socio) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {

            ps.setInt(1, socio.getId());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getEmail());

            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DAOException("Ya existe un socio con ese ID " + socio.getId(), e);
        } catch (SQLException sqle){
            throw new RuntimeException("Error al insertar el socio " + socio.getId(), sqle);
        }
    }

    @Override
    public boolean actualizar(Socio socio) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR))
        {
            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getEmail());
            ps.setInt(3, socio.getId());

            ps.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException("Error al actualizar el socio " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR))
        {
            ps.setInt(1, id);

            ps.executeUpdate();
        } catch (SQLException e){
            throw new RuntimeException("Error al eliminar el socio " + e.getMessage());
        }
        return false;
    }

    @Override
    public Socio buscarPorId(int id) throws DAOException {
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR))
        {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Socio(
                        rs.getInt("id_socio"),
                        rs.getString("nombre"),
                        rs.getString("email")
                );
            }
            return  null;
        } catch (SQLException e){
            throw new RuntimeException("Error al buscar el socio " + e.getMessage());
        }
    }
}
