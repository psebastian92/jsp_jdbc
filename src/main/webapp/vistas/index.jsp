<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario de Usuario</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilos-index.css">
</head>
<body class="body-container">
    <div class="main-container">
        <h1 class="title">Agregar Estudiante</h1>
        <p class="description">Completa el formulario para agregar un nuevo estudiante.</p>
        <form action="${pageContext.request.contextPath}/CrearDatos" method="post" class="form">
            <label for="nombre">Nombre:</label>
            <input type="text" id="nombre" name="nombre" required>
            
            <label for="apellido">Apellido:</label>
            <input type="text" id="apellido" name="apellido" required>
            
            <label for="curso">Curso:</label>
            <input type="text" id="curso" name="curso" required>
            
            <label for="calificacion">Calificación:</label>
            <input type="number" id="calificacion" name="calificacion" required min="0">
            
            <!-- Mostrar mensaje de error con la edad (si existe) -->
			<%
			String errorCalificacion = (String) request.getAttribute("errorCalificacion");
			if (errorCalificacion != null) {
			%>
			<div id="mensaje-error" class="mensaje-error">
			<i class="fas fa-exclamation-circle" style="color: #dc3545; margin-right: 5px;"></i>
				<!-- Ícono de error rojo -->
				<strong><%=errorCalificacion%></strong>
			</div>
			<%
			}
			%>
			
			<!-- Mostrar mensaje de éxito> -->
			<%
			String mensajeExito = (String) request.getAttribute("mensajeExito");
			if (mensajeExito != null) {
			%>

			<div id="mensaje-exito" class="mensaje-exito">
				<i class="fas fa-check-circle"
					style="color: #28a745; margin-right: 5px;"></i>
				<!-- Ícono de tilde verde -->
				<strong><%=mensajeExito%></strong>
			</div>
			<%
			}
			%>
            
            <button type="submit" class="button">Agregar estudiante</button>
            
            <div class="button">
				<a href="${pageContext.request.contextPath}/LeerDatos"
					class="submit-button link-button">Ver datos estudiantes</a>
			</div>
        </form>
    </div>
    
    	<!-- JavaScript para ocultar el mensaje de error después de 5 segundos -->
	<script>
		window.onload = function() {
			// Si el mensaje de error está presente
			var errorMessage = document.getElementById("mensaje-error");
			var succesMessage = document.getElementById("mensaje-exito");
			if (errorMessage) {
				// Desaparecer el mensaje después de 5 segundos (5000 milisegundos)
				setTimeout(function() {
					errorMessage.style.display = 'none';
				}, 5000);
			} else {
				setTimeout(function() {
					succesMessage.style.display = 'none';
				}, 5000);
			}
		};
	</script>
</body>
</html>
