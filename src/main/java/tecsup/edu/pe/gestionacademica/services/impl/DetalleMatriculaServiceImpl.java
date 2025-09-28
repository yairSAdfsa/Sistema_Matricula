package tecsup.edu.pe.gestionacademica.services.impl;

import tecsup.edu.pe.gestionacademica.models.daos.DetalleMatriculaDao;
import tecsup.edu.pe.gestionacademica.models.daos.impl.DetalleMatriculaDaoImpl;
import tecsup.edu.pe.gestionacademica.models.entities.DetalleMatricula;
import tecsup.edu.pe.gestionacademica.services.DetalleMatriculaService;

import java.util.List;

public class DetalleMatriculaServiceImpl implements DetalleMatriculaService {

    private DetalleMatriculaDao detalleMatriculaDao;

    public DetalleMatriculaServiceImpl() {
        detalleMatriculaDao = new DetalleMatriculaDaoImpl();
    }

    @Override
    public void registrar(DetalleMatricula detalle) throws Exception {
        detalleMatriculaDao.registrar(detalle);
    }

    @Override
    public void actualizar(DetalleMatricula detalle) throws Exception {
        detalleMatriculaDao.actualizar(detalle);
    }

    @Override
    public void eliminar(int idDetalle) throws Exception {
        detalleMatriculaDao.eliminar(idDetalle);
    }

    @Override
    public DetalleMatricula obtenerPorId(int idDetalle) throws Exception {
        return detalleMatriculaDao.obtenerPorId(idDetalle);
    }

    @Override
    public List<DetalleMatricula> listar() throws Exception {
        return detalleMatriculaDao.listar();
    }

    @Override
    public List<DetalleMatricula> listarPorMatricula(int idMatricula) throws Exception {
        return detalleMatriculaDao.listarPorMatricula(idMatricula);
    }
}
