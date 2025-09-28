package tecsup.edu.pe.gestionacademica.models.daos;

import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import java.util.List;

public interface AlumnoDao {

    void insertar(Alumno alumno) throws Exception;

    void actualizar(Alumno alumno) throws Exception;

    Alumno buscarPorId(int idAlumno) throws Exception;

    Alumno buscarPorCodigo(String codigoAlumno) throws Exception;

    List<Alumno> listar() throws Exception;


    void cambiarEstado(int idAlumno, String estado) throws Exception;
}

