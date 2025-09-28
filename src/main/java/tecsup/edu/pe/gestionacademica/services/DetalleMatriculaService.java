package tecsup.edu.pe.gestionacademica.services;

import tecsup.edu.pe.gestionacademica.models.entities.DetalleMatricula;
import java.util.List;

public interface DetalleMatriculaService {
    void registrar(DetalleMatricula detalle) throws Exception;
    void actualizar(DetalleMatricula detalle) throws Exception;
    void eliminar(int idDetalle) throws Exception;
    DetalleMatricula obtenerPorId(int idDetalle) throws Exception;
    List<DetalleMatricula> listar() throws Exception;
    List<DetalleMatricula> listarPorMatricula(int idMatricula) throws Exception;
}
