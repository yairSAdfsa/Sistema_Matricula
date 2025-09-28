<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Lista de Cursos</h2>
        <a href="curso?accion=nuevo" class="btn btn-primary">+ Nuevo Curso</a>
    </div>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Código</th>
            <th>Nombre</th>
            <th>Créditos</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="curso" items="${listaCursos}">
            <tr>
                <td>${curso.idCurso}</td>
                <td>${curso.codigo}</td>
                <td>${curso.nombre}</td>
                <td>${curso.creditos}</td>
                <td>
                    <span class="badge ${curso.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                            ${curso.estado}
                    </span>
                </td>
                <td>
                    <a href="curso?accion=editar&id=${curso.idCurso}" class="btn btn-sm btn-warning">Editar</a>
                    <a href="curso?accion=cambiarEstado&id=${curso.idCurso}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro de cambiar el estado del curso?');">
                        Cambiar Estado
                    </a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="../../layouts/footer.jsp" %>
