<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <h2>
        <c:if test="${matricula != null}">Editar Matrícula</c:if>
        <c:if test="${matricula == null}">Nueva Matrícula</c:if>
    </h2>

    <form action="matricula" method="post">
        <input type="hidden" name="idMatricula" value="${matricula.idMatricula}" />

        <div class="mb-3">
            <label for="idAlumno" class="form-label">Alumno</label>
            <select class="form-select" id="idAlumno" name="idAlumno" required>
                <option value="">--Seleccione un Alumno--</option>
                <c:forEach var="alumno" items="${listaAlumnos}">
                    <option value="${alumno.idAlumno}"
                            <c:if test="${matricula != null && matricula.idAlumno == alumno.idAlumno}">selected</c:if>>
                            ${alumno.nombres} ${alumno.apellidos}
                    </option>
                </c:forEach>
            </select>
        </div>


        <div class="mb-3">
            <label for="idPeriodo" class="form-label">Periodo Académico</label>
            <select class="form-select" id="idPeriodo" name="idPeriodo" required>
                <option value="">--Seleccione un Periodo--</option>
                <c:forEach var="periodo" items="${listaPeriodos}">
                    <option value="${periodo.idPeriodo}"
                            <c:if test="${matricula != null && matricula.idPeriodo == periodo.idPeriodo}">selected</c:if>>
                            ${periodo.nombrePeriodo}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="fechaMatricula" class="form-label">Fecha Matrícula</label>
            <input type="date" class="form-control" id="fechaMatricula" name="fechaMatricula"
                   value="${matricula.fechaMatricula}" required>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="activo" ${matricula.estado == 'activo' ? 'selected' : ''}>Activo</option>
                <option value="retirado" ${matricula.estado == 'retirado' ? 'selected' : ''}>Retirado</option>
                <option value="anulado" ${matricula.estado == 'anulado' ? 'selected' : ''}>Anulado</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="matricula?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<%@ include file="../../layouts/footer.jsp" %>
