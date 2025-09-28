package tecsup.edu.pe.gestionacademica.services.impl;

import tecsup.edu.pe.gestionacademica.models.daos.CursoDao;
import tecsup.edu.pe.gestionacademica.models.daos.impl.CursoDaoImpl;
import tecsup.edu.pe.gestionacademica.models.entities.Curso;
import tecsup.edu.pe.gestionacademica.services.CursoService;

import java.util.List;

public class CursoServiceImpl implements CursoService {

    private final CursoDao cursoDao;

    public CursoServiceImpl() {
        this.cursoDao = new CursoDaoImpl();
    }

    @Override
    public void registrar(Curso curso) throws Exception {
        if (curso.getCodigo() == null || curso.getCodigo().trim().isEmpty()) {
            throw new Exception("El código del curso es obligatorio");
        }
        if (curso.getNombre() == null || curso.getNombre().trim().isEmpty()) {
            throw new Exception("El nombre del curso es obligatorio");
        }
        if (curso.getCreditos() <= 0) {
            throw new Exception("Los créditos deben ser mayor a 0");
        }

        Curso existente = cursoDao.obtenerPorCodigo(curso.getCodigo());
        if (existente != null) {
            throw new Exception("Ya existe un curso con el código: " + curso.getCodigo());
        }

        cursoDao.registrar(curso);
    }

    @Override
    public void actualizar(Curso curso) throws Exception {
        if (curso.getIdCurso() <= 0) {
            throw new Exception("ID de curso inválido");
        }
        cursoDao.actualizar(curso);
    }

    @Override
    public Curso obtenerPorId(int idCurso) throws Exception {
        return cursoDao.obtenerPorId(idCurso);
    }

    @Override
    public Curso obtenerPorCodigo(String codigo) throws Exception {
        return cursoDao.obtenerPorCodigo(codigo);
    }

    @Override
    public List<Curso> listar() throws Exception {
        return cursoDao.listar();
    }

    @Override
    public void cambiarEstado(int idCurso, String estado) throws Exception {
        if (!"activo".equals(estado) && !"inactivo".equals(estado)) {
            throw new Exception("Estado de curso inválido");
        }
        cursoDao.cambiarEstado(idCurso, estado);
    }
}
