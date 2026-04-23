<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Persona</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/estilos-editar.css">
<!-- Ruta al CSS -->
</head>
<body>
	<div class="form-container">
		<h1 class="form-title">Editar Estudiante</h1>

		<!-- Formulario para editar persona -->
		<form action="${pageContext.request.contextPath}/EditarDatos"
			method="post" class="data-form">
			<!-- Campo oculto para enviar el ID de la persona -->
			<input type="hidden" name="idEstudiante" value="${idEstudiante}" />

			<div class="form-group">
				<label for="nuevoNombre" class="form-label">Editar
					nombre:</label> <input type="text" id="nuevoNombre"
					name="nuevoNombre" value="${nombre}" required
					class="form-input">
			</div>
			<div class="form-group">
				<label for="nuevoApellido" class="form-label">Editar
					apellido:</label> <input type="text" id="nuevoApellido"
					name="nuevoApellido" value="${apellido}" required
					class="form-input">
			</div>
			<div class="form-group">
				<label for="nuevoCurso" class="form-label">Editar curso:</label>
				<input type="text" id="nuevoCurso" name="nuevoCurso"
					value="${curso}" required class="form-input">
			</div>
			<div class="form-group">
				<label for="nuevaCalificacion" class="form-label">Editar calificacion:</label>
				<input type="text" id="nuevaCalificacion" name="nuevaCalificacion"
					value="${calificacion}" required class="form-input">
			</div>
			<!-- Botón para enviar el formulario y guardar los cambios -->
			<div class="button-container">
				<input type="submit" value="Guardar Cambios" class="submit-button">
			</div>

			<!-- Botón para regresar a la lista de personas -->
			<div class="button-container">
				<a href="${pageContext.request.contextPath}/LeerDatos"
					class="submit-button link-button">Volver al listado</a>
			</div>
		</form>
	</div>
</body>
</html>
