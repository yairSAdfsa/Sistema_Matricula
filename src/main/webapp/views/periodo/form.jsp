<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <h2>
        <c:if test="${periodo != null}">Editar Periodo Académico</c:if>
        <c:if test="${periodo == null}">Nuevo Periodo Académico</c:if>
    </h2>

    <form action="periodo" method="post">
        <input type="hidden" name="idPeriodo" value="${periodo.idPeriodo}"/>

        <div class="mb-3">
            <label for="nombrePeriodo" class="form-label">Nombre del Periodo</label>
            <input type="text" class="form-control" id="nombrePeriodo" name="nombrePeriodo"
                   value="${periodo.nombrePeriodo}" required>
        </div>

        <div class="mb-3">
            <label for="fechaInicio" class="form-label">Fecha Inicio</label>
            <input type="date" class="form-control" id="fechaInicio" name="fechaInicio"
                   value="${periodo.fechaInicio}" required>
        </div>

        <div class="mb-3">
            <label for="fechaFin" class="form-label">Fecha Fin</label>
            <input type="date" class="form-control" id="fechaFin" name="fechaFin"
                   value="${periodo.fechaFin}" required>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select class="form-select" id="estado" name="estado" required>
                <option value="activo" ${periodo.estado == 'activo' ? 'selected' : ''}>Activo</option>
                <option value="cerrado" ${periodo.estado == 'cerrado' ? 'selected' : ''}>Cerrado</option>
            </select>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="periodo?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

<%@ include file="../../layouts/footer.jsp" %>
