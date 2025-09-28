<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Lista de Matrículas</h2>
        <a href="matricula?accion=nuevo" class="btn btn-primary">+ Nueva Matrícula</a>
    </div>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Alumno</th>
            <th>Periodo Académico</th>
            <th>Fecha Matrícula</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="matricula" items="${matriculas}">
            <tr>
                <td>${matricula.idMatricula}</td>
                <td>${matricula.alumnoNombre}</td>
                <td>${matricula.periodoNombre}</td>
                <td>${matricula.fechaMatricula}</td>
                <td>
                    <span class="badge ${matricula.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                            ${matricula.estado}
                    </span>
                </td>
                <td>
                    <!-- Grupo 1: Editar -->
                    <div class="btn-group mb-1" role="group">
                        <a href="matricula?accion=editar&id=${matricula.idMatricula}" class="btn btn-sm btn-warning">Editar</a>
                    </div>

                    <a href="detalleMatricula?accion=listar&idMatricula=${matricula.idMatricula}" class="btn btn-sm btn-info mb-1">Ver cursos</a>

                    <div class="btn-group">
                        <button type="button" class="btn btn-sm btn-secondary dropdown-toggle" data-bs-toggle="dropdown">
                            Cambiar Estado
                        </button>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="matricula?accion=cambiarEstado&id=${matricula.idMatricula}&estado=activo" onclick="return confirm('Activar matrícula?')">Activo</a></li>
                            <li><a class="dropdown-item" href="matricula?accion=cambiarEstado&id=${matricula.idMatricula}&estado=retirado" onclick="return confirm('Retirar matrícula?')">Retirado</a></li>
                            <li><a class="dropdown-item" href="matricula?accion=cambiarEstado&id=${matricula.idMatricula}&estado=anulado" onclick="return confirm('Anular matrícula?')">Anulado</a></li>
                        </ul>
                    </div>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="../../layouts/footer.jsp" %>
