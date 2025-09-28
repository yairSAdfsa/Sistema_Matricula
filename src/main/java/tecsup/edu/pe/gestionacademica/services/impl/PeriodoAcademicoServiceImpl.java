package tecsup.edu.pe.gestionacademica.services.impl;

import tecsup.edu.pe.gestionacademica.models.daos.PeriodoAcademicoDao;
import tecsup.edu.pe.gestionacademica.models.daos.impl.PeriodoAcademicoDaoImpl;
import tecsup.edu.pe.gestionacademica.models.entities.PeriodoAcademico;
import tecsup.edu.pe.gestionacademica.services.PeriodoAcademicoService;

import java.util.List;

public class PeriodoAcademicoServiceImpl implements PeriodoAcademicoService {

    private PeriodoAcademicoDao periodoDao;

    public PeriodoAcademicoServiceImpl() {
        periodoDao = new PeriodoAcademicoDaoImpl();
    }

    @Override
    public List<PeriodoAcademico> listar() throws Exception {
        return periodoDao.listar();
    }

    @Override
    public PeriodoAcademico obtenerPorId(int id) throws Exception {
        return periodoDao.obtenerPorId(id);
    }

    @Override
    public void registrar(PeriodoAcademico periodo) throws Exception {
        if (periodo.getNombrePeriodo() == null || periodo.getNombrePeriodo().trim().isEmpty()) {
            throw new Exception("El nombre del periodo académico es obligatorio");
        }
        if (periodo.getFechaInicio() == null) {
            throw new Exception("La fecha de inicio es obligatoria");
        }
        if (periodo.getFechaFin() == null) {
            throw new Exception("La fecha de fin es obligatoria");
        }
        periodoDao.registrar(periodo);
    }

    @Override
    public void actualizar(PeriodoAcademico periodo) throws Exception {
        if (periodo.getNombrePeriodo() == null || periodo.getNombrePeriodo().trim().isEmpty()) {
            throw new Exception("El nombre del periodo académico es obligatorio");
        }
        if (periodo.getFechaInicio() == null) {
            throw new Exception("La fecha de inicio es obligatoria");
        }
        if (periodo.getFechaFin() == null) {
            throw new Exception("La fecha de fin es obligatoria");
        }
        periodoDao.actualizar(periodo);
    }

    @Override
    public void cambiarEstado(int id, String estado) throws Exception {
        periodoDao.cambiarEstado(id, estado);
    }
}
