package tecsup.edu.pe.gestionacademica.controllers;

import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import tecsup.edu.pe.gestionacademica.models.entities.Matricula;
import tecsup.edu.pe.gestionacademica.models.entities.PeriodoAcademico;
import tecsup.edu.pe.gestionacademica.services.AlumnoService;
import tecsup.edu.pe.gestionacademica.services.MatriculaService;
import tecsup.edu.pe.gestionacademica.services.PeriodoAcademicoService;
import tecsup.edu.pe.gestionacademica.services.impl.AlumnoServiceImpl;
import tecsup.edu.pe.gestionacademica.services.impl.MatriculaServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tecsup.edu.pe.gestionacademica.services.impl.PeriodoAcademicoServiceImpl;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "MatriculaController", urlPatterns = {"/matricula"})
public class MatriculaController extends HttpServlet {

    private MatriculaService matriculaService;
    private PeriodoAcademicoService periodoAcademicoService;
    private AlumnoService alumnoService;

    @Override
    public void init() throws ServletException {
        matriculaService = new MatriculaServiceImpl();
        alumnoService = new AlumnoServiceImpl();
        periodoAcademicoService = new PeriodoAcademicoServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "nuevo":
                case "editar":
                    List<Alumno> listaAlumnos = alumnoService.listar();
                    List<PeriodoAcademico> listaPeriodos = periodoAcademicoService.listar();
                    request.setAttribute("listaAlumnos", listaAlumnos);
                    request.setAttribute("listaPeriodos", listaPeriodos);

                    if (accion.equals("editar")) {
                        int idEditar = Integer.parseInt(request.getParameter("id"));
                        Matricula matriculaEditar = matriculaService.obtenerPorId(idEditar);
                        request.setAttribute("matricula", matriculaEditar);
                    }

                    request.getRequestDispatcher("views/matricula/form.jsp").forward(request, response);
                    break;

                case "cambiarEstado":
                    int idEstado = Integer.parseInt(request.getParameter("id"));
                    String nuevoEstado = request.getParameter("estado");
                    matriculaService.cambiarEstado(idEstado, nuevoEstado);
                    response.sendRedirect("matricula?accion=listar");
                    break;
                case "listar":
                default:
                    List<Matricula> matriculas = matriculaService.listar();
                    request.setAttribute("matriculas", matriculas);
                    request.getRequestDispatcher("views/matricula/lista.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("idMatricula");
        String idAlumnoStr = request.getParameter("idAlumno");
        String idPeriodoStr = request.getParameter("idPeriodo");
        String fechaMatriculaStr = request.getParameter("fechaMatricula");
        String estado = request.getParameter("estado");

        try {
            int idAlumno = Integer.parseInt(idAlumnoStr);
            int idPeriodo = Integer.parseInt(idPeriodoStr);
            Date fechaMatricula = Date.valueOf(fechaMatriculaStr);

            Matricula matricula = new Matricula();
            matricula.setIdAlumno(idAlumno);
            matricula.setIdPeriodo(idPeriodo);
            matricula.setFechaMatricula(fechaMatricula);
            matricula.setEstado(estado == null ? "activo" : estado);

            if (id == null || id.isEmpty()) {
                // registrar
                matriculaService.registrar(matricula);
            } else {

                matricula.setIdMatricula(Integer.parseInt(id));
                matriculaService.actualizar(matricula);
            }

            response.sendRedirect("matricula?accion=listar");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
