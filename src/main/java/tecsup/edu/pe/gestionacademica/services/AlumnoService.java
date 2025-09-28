package tecsup.edu.pe.gestionacademica.services;

import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import java.util.List;

public interface AlumnoService {

    void registrar(Alumno alumno) throws Exception;

    void actualizar(Alumno alumno) throws Exception;

    Alumno obtenerPorId(int idAlumno) throws Exception;

    Alumno obtenerPorCodigo(String codigoAlumno) throws Exception;

    List<Alumno> listar() throws Exception;

    void cambiarEstado(int idAlumno, String estado) throws Exception;
}
