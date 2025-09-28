package tecsup.edu.pe.gestionacademica.models.daos;

import tecsup.edu.pe.gestionacademica.models.entities.Matricula;
import java.util.List;

public interface MatriculaDao {
    void registrar(Matricula matricula) throws Exception;
    void actualizar(Matricula matricula) throws Exception;
    void cambiarEstado(int id, String estado) throws Exception;
    Matricula obtenerPorId(int id) throws Exception;
    List<Matricula> listar() throws Exception;
}
