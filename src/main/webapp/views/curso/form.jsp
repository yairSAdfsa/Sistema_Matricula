<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <h2><c:if test="${curso != null}">Editar Curso</c:if><c:if test="${curso == null}">Nuevo Curso</c:if></h2>

    <form action="curso" method="post">
        <input type="hidden" name="idCurso" value="${curso.idCurso}"/>

        <div class="mb-3">
            <label for="codigo" class="form-label">Código</label>
            <input type="text" class="form-control" id="codigo" name="codigo"
                   value="${curso.codigo}" required>
        </div>

        <div class="mb-3">
            <label for="nombre" class="form-label">Nombre</label>
            <input type="text" class="form-control" id="nombre" name="nombre"
                   value="${curso.nombre}" required>
        </div>

        <div class="mb-3">
            <label for="creditos" class="form-label">Créditos</label>
            <input type="number" class="form-control" id="creditos" name="creditos"
                   value="${curso.creditos}" required>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="activo" ${curso.estado == 'activo' ? 'selected' : ''}>Activo</option>
                <option value="inactivo" ${curso.estado == 'inactivo' ? 'selected' : ''}>Inactivo</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="curso?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<%@ include file="../../layouts/footer.jsp" %>
