<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Lista de Personas</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/estilos-leerdatos.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
<script>
        function toggleDeleteButton() {
            const checkboxes = document.querySelectorAll('input[name="idsSeleccionados"]');
            const deleteButton = document.getElementById('deleteSelectedButton');
            let isChecked = false;

            checkboxes.forEach((checkbox) => {
                if (checkbox.checked) {
                    isChecked = true;
                }
            });

            deleteButton.style.display = isChecked ? 'block' : 'none';
        }
    </script>
</head>
<body>
	<div class="contenedor">
		<h1 class="titulo">Lista de Estudiantes</h1>
		<form method="post"
			action="${pageContext.request.contextPath}/EliminarDatos">
			<table class="tabla">
				<thead>
					<tr>
						<th>Nombre</th>
						<th>Apellido</th>
						<th>Curso</th>
						<th>Calificación</th>
						<th>Acciones</th>
					</tr>
				</thead>
				<tbody>
					<%
					ResultSet conjuntoResultados = (ResultSet) request.getAttribute("conjuntoResultados");
					boolean tieneResultados = false;
					if (conjuntoResultados != null) {
						while (conjuntoResultados.next()) {
							tieneResultados = true;
							int identificador = conjuntoResultados.getInt("idEstudiante");
							String nombre = conjuntoResultados.getString("nombre");
							String apellido = conjuntoResultados.getString("apellido");
							String curso = conjuntoResultados.getString("curso");
							int calificacion = conjuntoResultados.getInt("calificacion");
					%>
					<tr>
						<td><%=nombre%></td>
						<td><%=apellido%></td>
						<td><%=curso%></td>
						<td><%=calificacion%></td>
						<td>
							<div class="contenedor-acciones">
								<!-- Botón para editar -->
								<button type="button" class="boton-accion boton-editar"
									onclick="editarRegistro('<%=identificador%>')">
									<i class="fas fa-edit"></i>
								</button>

								<!-- Botón para eliminar -->
								<button type="button" class="boton-accion boton-eliminar"
									onclick="eliminarRegistro('<%=identificador%>')">
									<i class="fas fa-trash"></i>
								</button>

								<!-- Checkbox para selección múltiple -->
								<input type="checkbox" name="idsSeleccionados"
									value="<%=identificador%>" onclick="toggleDeleteButton()">
							</div>
						</td>
					</tr>
					<%
					}
					}

					if (!tieneResultados) {
					%>
					<tr>
						<td colspan="5" class="sin-resultados">No hay resultados
							disponibles.</td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>

			<!-- Botón para eliminar seleccionados -->
			<div class="contenedor-boton-eliminarTodos" style="display: none;"
				id="deleteSelectedButton">
				<button type="submit" class="boton-eliminar-seleccionados"
					onclick="return confirm('¿Estás seguro de que deseas eliminar los registros seleccionados?');">
					Eliminar Seleccionados</button>
			</div>
		</form>

		<!-- Botón de regreso -->
		<div class="contenedor-boton-regresar">
			<a href="${pageContext.request.contextPath}/vistas/index.jsp"
				class="boton-regresar"> <i class="fas fa-undo"></i>
			</a>
		</div>
		<script>
    function editarRegistro(id) {
        // Redirige a la página de edición con el ID del estudiante
        window.location.href = '<%=request.getContextPath()%>/EditarDatos?id=' + id;
    }

    function eliminarRegistro(id) {
        // Redirige a la acción de eliminar con el ID del estudiante
        if (confirm('¿Estás seguro de que deseas eliminar este registro?')) {
            // Crear un formulario dinámico para la eliminación
            var form = document.createElement('form');
            form.method = 'POST';
            form.action = '<%=request.getContextPath()%>/EliminarDatos';

            // Añadir el campo hidden con el ID
            var hiddenField = document.createElement('input');
            hiddenField.type = 'hidden';
            hiddenField.name = 'idUnico';
            hiddenField.value = id;

            form.appendChild(hiddenField);
            document.body.appendChild(form);
            form.submit();
        }
    }
</script>
</body>
</html>
