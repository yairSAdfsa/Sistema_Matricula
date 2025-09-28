<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Detalle de Matrícula</h2>
        <a href="detalleMatricula?accion=nuevo&idMatricula=${idMatricula}" class="btn btn-primary">
            + Agregar Curso
        </a>
    </div>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Curso</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="detalle" items="${detalles}">
            <tr>
                <td>${detalle.idDetalle}</td>
                <td>${detalle.cursoNombre}</td>
                <td>
                        <span class="badge ${detalle.estado == 'matriculado' ? 'bg-success' : 'bg-secondary'}">
                                ${detalle.estado}
                        </span>
                </td>
                <td>
                    <a href="detalleMatricula?accion=editar&id=${detalle.idDetalle}" class="btn btn-sm btn-warning">Editar</a>
                    <a href="detalleMatricula?accion=eliminar&id=${detalle.idDetalle}&idMatricula=${detalle.idMatricula}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro de eliminar este curso de la matrícula?');">
                        Eliminar
                    </a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a href="matricula?accion=listar" class="btn btn-secondary">Volver a Matrículas</a>
</div>

<%@ include file="../../layouts/footer.jsp" %>
