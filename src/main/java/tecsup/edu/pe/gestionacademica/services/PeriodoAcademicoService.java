package tecsup.edu.pe.gestionacademica.services;

import tecsup.edu.pe.gestionacademica.models.entities.PeriodoAcademico;
import java.util.List;

public interface PeriodoAcademicoService {

    List<PeriodoAcademico> listar() throws Exception;

    PeriodoAcademico obtenerPorId(int id) throws Exception;

    void registrar(PeriodoAcademico periodo) throws Exception;

    void actualizar(PeriodoAcademico periodo) throws Exception;

    void cambiarEstado(int id, String estado) throws Exception;
}
