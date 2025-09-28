<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Lista de Periodos Académicos</h2>
        <a href="periodo?accion=nuevo" class="btn btn-primary">+ Nuevo Periodo</a>
    </div>

    <table class="table table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Fecha Inicio</th>
            <th>Fecha Fin</th>
            <th>Estado</th>
            <th>Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="periodo" items="${periodos}">
            <tr>
                <td>${periodo.idPeriodo}</td>
                <td>${periodo.nombrePeriodo}</td>
                <td>${periodo.fechaInicio}</td>
                <td>${periodo.fechaFin}</td>
                <td>
                    <span class="badge ${periodo.estado == 'activo' ? 'bg-success' : 'bg-secondary'}">
                            ${periodo.estado}
                    </span>
                </td>
                <td>
                    <a href="periodo?accion=editar&id=${periodo.idPeriodo}" class="btn btn-sm btn-warning">Editar</a>
                    <a href="periodo?accion=cambiarEstado&id=${periodo.idPeriodo}&estado=${periodo.estado == 'activo' ? 'cerrado' : 'activo'}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro de cambiar el estado del periodo?');">
                        Cambiar Estado
                    </a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

<%@ include file="../../layouts/footer.jsp" %>
