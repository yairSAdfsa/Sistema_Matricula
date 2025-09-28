<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ include file="../../layouts/header.jsp" %>
<%@ include file="../../layouts/navbar.jsp" %>

<div class="container mt-4">
    <h2>${alumno != null ? "Editar Alumno" : "Nuevo Alumno"}</h2>

    <form action="alumno" method="post" class="row g-3">
        <input type="hidden" name="accion" value="${alumno != null ? 'actualizar' : 'insertar'}"/>
        <input type="hidden" name="idAlumno" value="${alumno.idAlumno}"/>

        <div class="col-md-6">
            <label class="form-label">Código Alumno</label>
            <input type="text" name="codigoAlumno" value="${alumno.codigoAlumno}" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">DNI</label>
            <input type="text" name="dni" value="${alumno.dni}" maxlength="8" class="form-control">
        </div>

        <div class="col-md-6">
            <label class="form-label">Nombres</label>
            <input type="text" name="nombres" value="${alumno.nombres}" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Apellidos</label>
            <input type="text" name="apellidos" value="${alumno.apellidos}" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Email</label>
            <input type="email" name="email" value="${alumno.email}" class="form-control">
        </div>

        <div class="col-md-6">
            <label class="form-label">Teléfono</label>
            <input type="text" name="telefono" value="${alumno.telefono}" class="form-control">
        </div>

        <div class="col-md-12">
            <label class="form-label">Dirección</label>
            <input type="text" name="direccion" value="${alumno.direccion}" class="form-control">
        </div>

        <div class="col-md-6">
            <label class="form-label">Fecha de Nacimiento</label>
            <input type="date" name="fechaNacimiento" value="${alumno.fechaNacimiento}" class="form-control">
        </div>

        <div class="col-md-6">
            <label class="form-label">Estado</label>
            <select name="estado" class="form-select">
                <option value="activo" ${alumno.estado == 'activo' ? 'selected' : ''}>Activo</option>
                <option value="inactivo" ${alumno.estado == 'inactivo' ? 'selected' : ''}>Inactivo</option>
            </select>
        </div>

        <div class="col-12">
            <button type="submit" class="btn btn-success">Guardar</button>
            <a href="alumno?accion=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>

<%@ include file="../../layouts/footer.jsp" %>
