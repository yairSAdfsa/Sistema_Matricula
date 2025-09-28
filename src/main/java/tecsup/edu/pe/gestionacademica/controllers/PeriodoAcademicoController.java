package tecsup.edu.pe.gestionacademica.controllers;

import tecsup.edu.pe.gestionacademica.models.entities.PeriodoAcademico;
import tecsup.edu.pe.gestionacademica.services.PeriodoAcademicoService;
import tecsup.edu.pe.gestionacademica.services.impl.PeriodoAcademicoServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "PeriodoAcademicoController", urlPatterns = {"/periodo"})
public class PeriodoAcademicoController extends HttpServlet {

    private PeriodoAcademicoService periodoService;

    @Override
    public void init() throws ServletException {
        periodoService = new PeriodoAcademicoServiceImpl();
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
                    request.getRequestDispatcher("views/periodo/form.jsp").forward(request, response);
                    break;
                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    PeriodoAcademico periodoEditar = periodoService.obtenerPorId(idEditar);
                    request.setAttribute("periodo", periodoEditar);
                    request.getRequestDispatcher("views/periodo/form.jsp").forward(request, response);
                    break;
                case "cambiarEstado":
                    int idEstado = Integer.parseInt(request.getParameter("id"));
                    String nuevoEstado = request.getParameter("estado");
                    periodoService.cambiarEstado(idEstado, nuevoEstado);
                    response.sendRedirect("periodo?accion=listar");
                    break;
                case "listar":
                default:
                    List<PeriodoAcademico> periodos = periodoService.listar();
                    request.setAttribute("periodos", periodos);
                    request.getRequestDispatcher("views/periodo/lista.jsp").forward(request, response);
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

        String id = request.getParameter("idPeriodo");
        String nombrePeriodo = request.getParameter("nombrePeriodo");
        String fechaInicio = request.getParameter("fechaInicio");
        String fechaFin = request.getParameter("fechaFin");
        String estado = request.getParameter("estado");

        try {
            PeriodoAcademico periodo = new PeriodoAcademico();
            periodo.setNombrePeriodo(nombrePeriodo);
            periodo.setFechaInicio(Date.valueOf(fechaInicio));
            periodo.setFechaFin(Date.valueOf(fechaFin));
            periodo.setEstado(estado == null ? "activo" : estado);

            if (id == null || id.isEmpty()) {
                periodoService.registrar(periodo);
            } else {
                periodo.setIdPeriodo(Integer.parseInt(id));
                periodoService.actualizar(periodo);
            }

            response.sendRedirect("periodo?accion=listar");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
