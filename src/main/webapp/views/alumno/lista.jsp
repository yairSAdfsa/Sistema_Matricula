<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Lista de Alumnos</h2>
        <a href="alumno?accion=nuevo" class="btn btn-primary">+ Nuevo Alumno</a>
    </div>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Código</th>
            <th>Nombres</th>
            <th>Apellidos</th>
            <th>DNI</th>
            <th>Email</th>
            <th>Teléfono</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="alumno" items="${listaAlumnos}">
            <tr>
                <td>${alumno.idAlumno}</td>
                <td>${alumno.codigoAlumno}</td>
                <td>${alumno.nombres}</td>
                <td>${alumno.apellidos}</td>
                <td>${alumno.dni}</td>
                <td>${alumno.email}</td>
                <td>${alumno.telefono}</td>
                <td>
                    <span class="badge ${alumno.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                            ${alumno.estado}
                    </span>
                </td>
                <td>
                    <a href="alumno?accion=editar&id=${alumno.idAlumno}" class="btn btn-sm btn-warning">Editar</a>
                    <a href="alumno?accion=cambiarEstado&id=${alumno.idAlumno}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro de cambiar el estado del alumno?');">
                        Cambiar Estado
                    </a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="../../layouts/footer.jsp" %>
