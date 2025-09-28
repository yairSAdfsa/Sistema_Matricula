<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <h2>
        <c:if test="${detalle != null}">Editar Curso</c:if>
        <c:if test="${detalle == null}">Agregar Curso</c:if>
    </h2>

    <form action="detalleMatricula" method="post">
        <input type="hidden" name="idDetalle" value="${detalle.idDetalle}" />
        <input type="hidden" name="idMatricula" value="${idMatricula}" />

        <div class="mb-3">
            <label for="idCurso" class="form-label">Curso</label>
            <select class="form-select" id="idCurso" name="idCurso" required>
                <c:forEach var="curso" items="${listaCursos}">
                    <option value="${curso.idCurso}"
                        ${detalle != null && detalle.idCurso == curso.idCurso ? 'selected' : ''}>
                            ${curso.codigo} - ${curso.nombre}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="matriculado" ${detalle.estado == 'matriculado' ? 'selected' : ''}>Matriculado</option>
                <option value="retirado" ${detalle.estado == 'retirado' ? 'selected' : ''}>Retirado</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="detalleMatricula?accion=listar&idMatricula=${idMatricula}" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<%@ include file="../../layouts/footer.jsp" %>
