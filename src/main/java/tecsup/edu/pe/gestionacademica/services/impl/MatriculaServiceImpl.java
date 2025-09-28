package tecsup.edu.pe.gestionacademica.services.impl;

import tecsup.edu.pe.gestionacademica.models.daos.MatriculaDao;
import tecsup.edu.pe.gestionacademica.models.daos.impl.MatriculaDaoImpl;
import tecsup.edu.pe.gestionacademica.models.entities.Matricula;
import tecsup.edu.pe.gestionacademica.services.MatriculaService;

import java.util.List;

public class MatriculaServiceImpl implements MatriculaService {

    private MatriculaDao matriculaDao = new MatriculaDaoImpl();

    @Override
    public void registrar(Matricula matricula) throws Exception {
        if (matricula.getIdAlumno() <= 0) throw new Exception("Debe seleccionar un alumno");
        if (matricula.getIdPeriodo() <= 0) throw new Exception("Debe seleccionar un periodo");
        matriculaDao.registrar(matricula);
    }

    @Override
    public void actualizar(Matricula matricula) throws Exception {
        matriculaDao.actualizar(matricula);
    }

    @Override
    public void cambiarEstado(int id, String estado) throws Exception {
        matriculaDao.cambiarEstado(id, estado);
    }

    @Override
    public Matricula obtenerPorId(int id) throws Exception {
        return matriculaDao.obtenerPorId(id);
    }

    @Override
    public List<Matricula> listar() throws Exception {
        return matriculaDao.listar();
    }
}
