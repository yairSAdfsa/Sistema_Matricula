package tecsup.edu.pe.gestionacademica.services.impl;

import tecsup.edu.pe.gestionacademica.models.daos.AlumnoDao;
import tecsup.edu.pe.gestionacademica.models.daos.impl.AlumnoDaoImpl;
import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import tecsup.edu.pe.gestionacademica.services.AlumnoService;

import java.util.List;

public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoDao alumnoDao;

    public AlumnoServiceImpl() {
        this.alumnoDao = new AlumnoDaoImpl();
    }

    @Override
    public void registrar(Alumno alumno) throws Exception {
        if (alumno.getCodigoAlumno() == null || alumno.getCodigoAlumno().isEmpty()) {
            throw new Exception("El código del alumno es obligatorio");
        }
        if (alumno.getNombres() == null || alumno.getNombres().isEmpty()) {
            throw new Exception("El nombre del alumno es obligatorio");
        }
        if (alumno.getApellidos() == null || alumno.getApellidos().isEmpty()) {
            throw new Exception("El apellido del alumno es obligatorio");
        }

        Alumno existente = alumnoDao.buscarPorCodigo(alumno.getCodigoAlumno());
        if (existente != null) {
            throw new Exception("Ya existe un alumno con el código: " + alumno.getCodigoAlumno());
        }

        alumnoDao.insertar(alumno);
    }

    @Override
    public void actualizar(Alumno alumno) throws Exception {
        if (alumno.getIdAlumno() <= 0) {
            throw new Exception("El ID de alumno no es válido");
        }
        alumnoDao.actualizar(alumno);
    }

    @Override
    public Alumno obtenerPorId(int idAlumno) throws Exception {
        return alumnoDao.buscarPorId(idAlumno);
    }

    @Override
    public Alumno obtenerPorCodigo(String codigoAlumno) throws Exception {
        return alumnoDao.buscarPorCodigo(codigoAlumno);
    }

    @Override
    public List<Alumno> listar() throws Exception {
        return alumnoDao.listar();
    }

    @Override
    public void cambiarEstado(int idAlumno, String estado) throws Exception {
        if (!estado.equals("activo") && !estado.equals("inactivo")) {
            throw new Exception("Estado no válido: " + estado);
        }
        alumnoDao.cambiarEstado(idAlumno, estado);
    }
}
