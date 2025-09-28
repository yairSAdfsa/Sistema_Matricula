package tecsup.edu.pe.gestionacademica.controllers;

import tecsup.edu.pe.gestionacademica.models.entities.Curso;
import tecsup.edu.pe.gestionacademica.services.CursoService;
import tecsup.edu.pe.gestionacademica.services.impl.CursoServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "CursoController", urlPatterns = {"/curso"})
public class CursoController extends HttpServlet {

    private CursoService cursoService;

    @Override
    public void init() throws ServletException {
        cursoService = new CursoServiceImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        try {
            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("views/curso/form.jsp").forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Curso cursoEditar = cursoService.obtenerPorId(idEditar);
                    request.setAttribute("curso", cursoEditar);
                    request.getRequestDispatcher("views/curso/form.jsp").forward(request, response);
                    break;

                case "cambiarEstado":
                    int idEstado = Integer.parseInt(request.getParameter("id"));
                    Curso cur = cursoService.obtenerPorId(idEstado);
                    String nuevo = "activo".equals(cur.getEstado()) ? "inactivo" : "activo";
                    cursoService.cambiarEstado(idEstado, nuevo);
                    response.sendRedirect("curso?accion=listar");
                    break;

                case "listar":
                default:
                    List<Curso> cursos = cursoService.listar();
                    request.setAttribute("listaCursos", cursos);
                    request.getRequestDispatcher("views/curso/lista.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("idCurso");
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String creditosStr = request.getParameter("creditos");
        String estado = request.getParameter("estado");

        try {
            int creditos = 0;
            if (creditosStr != null && !creditosStr.isEmpty()) {
                try {
                    creditos = Integer.parseInt(creditosStr);
                } catch (NumberFormatException nfe) {
                    throw new ServletException("Créditos inválidos");
                }
            }

            Curso curso = new Curso();
            curso.setCodigo(codigo);
            curso.setNombre(nombre);
            curso.setCreditos(creditos);
            curso.setEstado(estado == null ? "activo" : estado);

            if (id == null || id.isEmpty()) {
                cursoService.registrar(curso);
            } else {
                curso.setIdCurso(Integer.parseInt(id));
                cursoService.actualizar(curso);
            }

            response.sendRedirect("curso?accion=listar");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
