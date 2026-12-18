package dao.implementaciones;

import conexion.ConexionBD;
import dao.AlumnoDAO;
import dao.DAOException;
import modelo.Alumno;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlumnoDAOImpl implements AlumnoDAO {
    // Definir strings para insertar y buscar por id

    private final String SQL_INSERTAR = "INSERT INTO alumnos(nombre, email, ciclo) VALUES (?,?,?)";
    private final String SQL_BUSCAR = "SELECT * FROM alumnos WHERE id_alumno = ?";
    private final String SQL_LISTAR = "SELECT * FROM alumnos ORDER BY id_alumno";
    private final String SQL_BUSCARPORCICLO = "SELECT * FROM alumnos WHERE ciclo = ? ORDER BY nombre ASC";

    private final String SQL_COLUMNAS = "SELECT * FROM alumnos LIMIT 0";

    // Atributo ConexionBD
    private final ConexionBD conn;

    //Contrusctor de la clase
    public AlumnoDAOImpl(ConexionBD conn) {
        this.conn = conn;
    }

    // Metodos a implementar
    @Override
    public Alumno insertar(Alumno alumno) throws DAOException {
        try (Connection conexion = conn.obtenerConexion();
                PreparedStatement ps =conexion.prepareStatement(SQL_INSERTAR,
                        Statement.RETURN_GENERATED_KEYS)
        ){
            ps.setString(1, alumno.getNombre());
            ps.setString(2, alumno.getEmail());
            ps.setString(3, alumno.getCiclo());
            ps.executeUpdate();

            try (ResultSet rsClaves = ps.getGeneratedKeys()){
                if (rsClaves.next()){
                    int idGenerado = rsClaves.getInt(1);
                    return new Alumno(idGenerado, alumno.getNombre(),
                            alumno.getEmail(), alumno.getCiclo());
                }
                throw new SQLException("La BBDD no ha generado clave");
                //return null;
            }

        }catch (SQLIntegrityConstraintViolationException e){
            throw new DAOException("Ya existia un alumno con ese email " + alumno.getEmail(), e);
        } catch (SQLException sqle) {
            throw new DAOException("Error en insertar Alumno " + alumno.getNombre(), sqle);
        }
    }

    @Override
    public Alumno buscar(int id) throws DAOException {
        try (Connection conexion = conn.obtenerConexion();
        PreparedStatement ps = conexion.prepareStatement(SQL_BUSCAR)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }catch (SQLException e){
            throw new DAOException("Error en buscar Alumno " + id, e);
        }
    }

    @Override
    public List<Alumno> listar() throws DAOException {
//        ArrayList<Alumno> listaAlumno = new ArrayList<>();
//        try (Connection conexion = conn.obtenerConexion();
//             PreparedStatement ps = conexion.prepareStatement(SQL_LISTAR)) {
//            ResultSet rs = ps.executeQuery();
//            while(rs.next()){
//                listaAlumno.add(new Alumno(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
//            }
//            return listaAlumno;
//        }catch (SQLException e){
//            throw new DAOException("Error en buscar Alumno " + e);
//        }
        try (Connection conexion = conn.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            List<Alumno> alumnos = new ArrayList<>();
            while (rs.next()) {
                alumnos.add(mapear(rs));
            }
            return alumnos;
        } catch (SQLException e) {
            throw new DAOException("Error en listar alumnos ", e);
        }
    }

    @Override
    public List<Alumno> buscarPorCiclo(String ciclo) throws DAOException {
//        ArrayList<Alumno> listaAlumno = new ArrayList<>();
//        try (Connection conexion = conn.obtenerConexion();
//             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCARPORCICLO)
//        ){
//            ps.setString(1, ciclo);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                listaAlumno.add(new Alumno(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
//            }
//            return listaAlumno;
//        }catch (SQLException e){
//            throw new DAOException("Error en buscar Alumno " + ciclo, e);
//        }
        try (Connection conexion = conn.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_BUSCARPORCICLO);
             ResultSet rs = ps.executeQuery()) {
            List<Alumno> alumnos = new ArrayList<>();
            while (rs.next()) {
                alumnos.add(mapear(rs));
            }
            return alumnos;
        } catch (SQLException e) {
            throw new DAOException("Error en buscar por ciclo ", e);
        }
    }

    @Override
    public List<String> nombresColumnas() throws DAOException {
        try (Connection conexion = conn.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(SQL_COLUMNAS);
             ResultSet rs = ps.executeQuery()) {
            ResultSetMetaData metadatos = rs.getMetaData();
            List<String> nombreColumnas = new ArrayList<>();
            for (int i = 1; i <= metadatos.getColumnCount(); i++) {
                nombresColumnas().add(metadatos.getColumnLabel(i));
            }
            return nombreColumnas;
        } catch (SQLException e){
            throw new DAOException("Error en nombresColumnas ", e);
        }
    }

    private Alumno mapear(ResultSet rs) throws SQLException {
        return new Alumno(
                rs.getInt(1),
                rs.getString(2),
                rs.getString(3),
                rs.getString(4));
    }
}
