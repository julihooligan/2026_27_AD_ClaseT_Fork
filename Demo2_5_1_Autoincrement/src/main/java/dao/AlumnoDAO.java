package dao;

import modelo.Alumno;
import java.util.List;

public interface AlumnoDAO {
    Alumno insertar(Alumno alumno) throws DAOException;
    Alumno buscar(int id) throws DAOException;
    List<Alumno> listar() throws DAOException;
    List<Alumno> buscarPorCiclo(String ciclo) throws DAOException;
    List<String> nombresColumnas() throws DAOException;

    // NUEVO METODO
    // Ana Garcia - Java - Sra. Diaz -
}
