<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">

<nav class="navbar navbar-expand-lg custom-navbar">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/index.jsp">Gestión Académica</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/alumno?action=listar">Alumnos</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/curso?accion=listar">Cursos</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/periodo?accion=listar">Periodo Académico</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/matricula?accion=listar">Matrículas</a></li>
            </ul>
        </div>
    </div>
</nav>
