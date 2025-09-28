<%@ include file="layouts/header.jsp" %>
<%@ include file="layouts/navbar.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sistema de Gestión Académica</title>
</head>
<body>
<div class="container mt-5">
    <div class="text-center mb-5">
        <h1>Bienvenido al Sistema de Gestion Academica</h1>
        <p class="lead">Aqui podra gestionar todos los procesos relacionados a alumnos, cursos, matriculas y periodos academicos.</p>
    </div>

    <div class="row text-center">
        <div class="col-md-3 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Alumnos</h5>
                    <p class="card-text">Registrar, editar y listar todos los alumnos del sistema.</p>
                    <a href="alumno?accion=listar" class="btn btn-primary">Ir a Alumnos</a>
                </div>
            </div>
        </div>

        <div class="col-md-3 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Cursos</h5>
                    <p class="card-text">Administrar cursos y asignaturas disponibles para los alumnos.</p>
                    <a href="curso?accion=listar" class="btn btn-primary">Ir a Cursos</a>
                </div>
            </div>
        </div>

        <div class="col-md-3 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Matriculas</h5>
                    <p class="card-text">Gestionar la inscripcion de alumnos en cada periodo academico.</p>
                    <a href="matricula?accion=listar" class="btn btn-primary">Ir a Matriculas</a>
                </div>
            </div>
        </div>

        <div class="col-md-3 mb-4">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Periodos Academicos</h5>
                    <p class="card-text">Administrar los periodos academicos del sistema.</p>
                    <a href="periodo?accion=listar" class="btn btn-primary">Ir a Periodos</a>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="layouts/footer.jsp" %>
</body>
</html>
