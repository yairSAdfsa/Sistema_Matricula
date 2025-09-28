package tecsup.edu.pe.gestionacademica.services;

import tecsup.edu.pe.gestionacademica.models.entities.Curso;
import java.util.List;

public interface CursoService {

    void registrar(Curso curso) throws Exception;

    void actualizar(Curso curso) throws Exception;

    Curso obtenerPorId(int idCurso) throws Exception;

    Curso obtenerPorCodigo(String codigo) throws Exception;

    List<Curso> listar() throws Exception;

    void cambiarEstado(int idCurso, String estado) throws Exception;
}
