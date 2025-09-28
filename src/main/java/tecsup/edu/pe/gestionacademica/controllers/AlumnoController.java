package tecsup.edu.pe.gestionacademica.controllers;

import tecsup.edu.pe.gestionacademica.models.entities.Alumno;
import tecsup.edu.pe.gestionacademica.services.AlumnoService;
import tecsup.edu.pe.gestionacademica.services.impl.AlumnoServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet(name = "AlumnoController", urlPatterns = {"/alumno"})
public class AlumnoController extends HttpServlet {

    private AlumnoService alumnoService;

    @Override
    public void init() throws ServletException {
        alumnoService = new AlumnoServiceImpl();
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
                    request.getRequestDispatcher("views/alumno/form.jsp").forward(request, response);
                    break;
                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Alumno alumnoEditar = alumnoService.obtenerPorId(idEditar);
                    request.setAttribute("alumno", alumnoEditar);
                    request.getRequestDispatcher("views/alumno/form.jsp").forward(request, response);
                    break;
                case "cambiarEstado":
                    int idEstado = Integer.parseInt(request.getParameter("id"));
                    Alumno alumno = alumnoService.obtenerPorId(idEstado);

                    String nuevoEstado = alumno.getEstado().equals("activo") ? "inactivo" : "activo";
                    alumnoService.cambiarEstado(idEstado, nuevoEstado);

                    response.sendRedirect("alumno?accion=listar");
                    break;

                case "listar":
                default:
                    List<Alumno> alumnos = alumnoService.listar();
                    request.setAttribute("listaAlumnos", alumnos);
                    request.getRequestDispatcher("views/alumno/lista.jsp").forward(request, response);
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

        String id = request.getParameter("idAlumno");
        String codigoAlumno = request.getParameter("codigoAlumno");
        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String dni = request.getParameter("dni");
        String email = request.getParameter("email");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNacimiento = request.getParameter("fechaNacimiento");
        String estado = request.getParameter("estado");

        Alumno alumno = new Alumno();
        alumno.setCodigoAlumno(codigoAlumno);
        alumno.setNombres(nombres);
        alumno.setApellidos(apellidos);
        alumno.setDni(dni);
        alumno.setEmail(email);
        alumno.setTelefono(telefono);
        alumno.setDireccion(direccion);
        alumno.setFechaNacimiento(Date.valueOf(fechaNacimiento));
        alumno.setEstado(estado);

        try {
            if (id == null || id.isEmpty()) {
                alumnoService.registrar(alumno);
            } else {
                alumno.setIdAlumno(Integer.parseInt(id));
                alumnoService.actualizar(alumno);
            }
            response.sendRedirect("alumno?accion=listar");

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(e);
        }
    }
}
