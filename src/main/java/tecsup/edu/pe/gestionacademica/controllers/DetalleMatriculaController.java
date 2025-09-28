package tecsup.edu.pe.gestionacademica.controllers;

import tecsup.edu.pe.gestionacademica.models.entities.DetalleMatricula;
import tecsup.edu.pe.gestionacademica.models.entities.Curso;
import tecsup.edu.pe.gestionacademica.models.entities.Matricula;
import tecsup.edu.pe.gestionacademica.services.DetalleMatriculaService;
import tecsup.edu.pe.gestionacademica.services.CursoService;
import tecsup.edu.pe.gestionacademica.services.MatriculaService;
import tecsup.edu.pe.gestionacademica.services.impl.DetalleMatriculaServiceImpl;
import tecsup.edu.pe.gestionacademica.services.impl.CursoServiceImpl;
import tecsup.edu.pe.gestionacademica.services.impl.MatriculaServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "DetalleMatriculaController", urlPatterns = {"/detalleMatricula"})
public class DetalleMatriculaController extends HttpServlet {

    private DetalleMatriculaService detalleService;
    private CursoService cursoService;
    private MatriculaService matriculaService;

    @Override
    public void init() throws ServletException {
        detalleService = new DetalleMatriculaServiceImpl();
        cursoService = new CursoServiceImpl();
        matriculaService = new MatriculaServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        try {
            switch (accion) {
                case "nuevo": {
                    // Capturar el idMatricula desde la URL
                    String idMatriculaStr = request.getParameter("idMatricula");
                    if (idMatriculaStr == null || idMatriculaStr.isEmpty()) {
                        throw new ServletException("Debe seleccionar una matrícula antes de agregar cursos");
                    }
                    int idMatricula = Integer.parseInt(idMatriculaStr);
                    request.setAttribute("idMatricula", idMatricula);

                    // Lista de cursos disponibles
                    List<Curso> listaCursos = cursoService.listar();
                    request.setAttribute("listaCursos", listaCursos);

                    request.getRequestDispatcher("views/detalleMatricula/form.jsp").forward(request, response);
                    break;
                }
                case "editar": {
                    // Lista de cursos disponibles
                    List<Curso> listaCursosEditar = cursoService.listar();
                    request.setAttribute("listaCursos", listaCursosEditar);

                    // Obtener el detalle existente
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    DetalleMatricula detalle = detalleService.obtenerPorId(idEditar);
                    request.setAttribute("detalle", detalle);

                    // También pasamos la matrícula asociada al detalle
                    request.setAttribute("idMatricula", detalle.getIdMatricula());

                    request.getRequestDispatcher("views/detalleMatricula/form.jsp").forward(request, response);
                    break;
                }


                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    detalleService.eliminar(idEliminar);
                    response.sendRedirect("detalleMatricula?accion=listar&idMatricula=" + request.getParameter("idMatricula"));
                    break;

                case "listar":
                default:
                    int idMatricula = Integer.parseInt(request.getParameter("idMatricula"));
                    List<DetalleMatricula> detalles = detalleService.listarPorMatricula(idMatricula);
                    request.setAttribute("detalles", detalles);
                    request.setAttribute("idMatricula", idMatricula);
                    request.getRequestDispatcher("views/detalleMatricula/lista.jsp").forward(request, response);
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

        String id = request.getParameter("idDetalle");
        String idMatriculaStr = request.getParameter("idMatricula");
        String idCursoStr = request.getParameter("idCurso");
        String estado = request.getParameter("estado");

        try {
            int idMatricula = Integer.parseInt(idMatriculaStr);
            int idCurso = Integer.parseInt(idCursoStr);

            DetalleMatricula detalle = new DetalleMatricula();
            detalle.setIdMatricula(idMatricula);
            detalle.setIdCurso(idCurso);
            detalle.setEstado(estado == null ? "matriculado" : estado);

            if (id == null || id.isEmpty()) {
                detalleService.registrar(detalle);
            } else {
                detalle.setIdDetalle(Integer.parseInt(id));
                detalleService.actualizar(detalle);
            }

            response.sendRedirect("detalleMatricula?accion=listar&idMatricula=" + idMatricula);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
