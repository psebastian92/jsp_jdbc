package com.logica;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EditarDatos")
public class EditarDatos extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String idStr = request.getParameter("id");

		// Validar que se haya pasado el id
		if (idStr == null || idStr.isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/vistas/error.jsp?error=missing_id");
			return;
		}

		int id = Integer.parseInt(idStr);
		try (Connection conexion = ConexionBD.obtenerConexion()) {
			String sql = "SELECT nombre, apellido, curso, calificacion FROM datosestudiantes WHERE idEstudiante = ?";
			try (PreparedStatement statement = conexion.prepareStatement(sql)) {
				statement.setInt(1, id);
				try (ResultSet resultSet = statement.executeQuery()) {
					if (resultSet.next()) {
						String nombre = resultSet.getString("nombre");
						String apellido = resultSet.getString("apellido");
						String curso = resultSet.getString("curso");
						int calificacion = resultSet.getInt("calificacion");

						// Pasar los datos como atributos a la página JSP
						request.setAttribute("idEstudiante", id);
						request.setAttribute("nombre", nombre);
						request.setAttribute("apellido", apellido);
						request.setAttribute("curso", curso);
						request.setAttribute("calificacion", calificacion);

						request.getRequestDispatcher("vistas/PaginaEditarDatos.jsp").forward(request, response);
					} else {
						response.sendRedirect(request.getContextPath() + "/vistas/error.jsp?error=no_such_record");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/vistas/error.jsp?error=database_error");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Obtener parámetros del formulario
		String idStr = request.getParameter("idEstudiante");
		
		String nuevoNombre = request.getParameter("nuevoNombre"); // Mismo nombre que en el label de "PaginaEditarDatos":
																	// nombreDatos
		String nuevoApellido = request.getParameter("nuevoApellido"); // Mismo nombre que en el label de
																		// "PaginaEditarDatos":
																		// apellidoDatos
		String nuevoCurso = request.getParameter("nuevoCurso"); // Mismo nombre que en el label de "PaginaEditarDatos":

		String nuevaCalificacionString = request.getParameter("nuevaCalificacion");

		if (idStr == null || idStr.isEmpty()) {

			return;
		}
		// edadDatos
		// Validar parámetros
		if (nuevoNombre == null || nuevoNombre.trim().isEmpty() || nuevoApellido == null
				|| nuevoApellido.trim().isEmpty() || nuevoCurso == null || nuevoCurso.trim().isEmpty()
				|| nuevaCalificacionString == null || nuevaCalificacionString.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Todos los campos son obligatorios.");
			return;
		}

		// Convertir calificacion a un entero, ya que del formulario se recibio como
		// String.
		int nuevaCalificacion = 0;
		try {
			nuevaCalificacion = Integer.parseInt(nuevaCalificacionString);

			// Validamos si la calificación está fuera del rango permitido
			if (nuevaCalificacion < 0 || nuevaCalificacion > 10) {
				throw new Exception(); // Excepción personalizada
			}

		} catch (NumberFormatException e) {
			// Error si la entrada no es un número entero
			request.setAttribute("errorCalificacion", "La calificacion debe ser un número entero.");
			request.setAttribute("nombre", nuevoNombre);
			request.setAttribute("apellido", nuevoApellido);
			request.setAttribute("curso", nuevoCurso);
			request.setAttribute("nuevaCalificacion", nuevaCalificacion);
			request.setAttribute("id", idStr);
			request.getRequestDispatcher("/vistas/PaginaEditarDatos.jsp").forward(request, response);
			return;
		} catch (Exception e) {
			// Error si la calificación está fuera del rango 0-10
			request.setAttribute("errorCalificacion", "La calificacion debe estar entre 0 y 10.");
			request.setAttribute("nombre", nuevoNombre);
			request.setAttribute("apellido", nuevoApellido);
			request.setAttribute("curso", nuevoCurso);
			request.setAttribute("calificacion", nuevaCalificacion);
			request.setAttribute("id", idStr);
			request.getRequestDispatcher("/vistas/PaginaEditarDatos.jsp").forward(request, response);
			return;

		}

		int id;
		try {
			id = Integer.parseInt(idStr);
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/vistas/error.jsp?error=id");
			// response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Error al obtener
			// ID.");
			return;
		}

		// Actualizar datos en la base de datos
		try (Connection conexion = ConexionBD.obtenerConexion()) {
			String sql = "UPDATE datosestudiantes SET nombre = ?, apellido = ?, curso = ?, calificacion = ? WHERE idEstudiante = ?";
			try (PreparedStatement statement = conexion.prepareStatement(sql)) {
				statement.setString(1, nuevoNombre);
				statement.setString(2, nuevoApellido);
				statement.setString(3, nuevoCurso);
				statement.setInt(4, nuevaCalificacion);
				statement.setInt(5, id);
				int filasAfectadas = statement.executeUpdate();
				if (filasAfectadas > 0) {
					request.getRequestDispatcher("/LeerDatos").forward(request, response); // Redirige de
					// éxito
				} else {
					response.sendRedirect(request.getContextPath() + "/LeerDatos"); // Redirige a una página de
																					// error
				}

			}
		} catch (SQLException e) {
			e.printStackTrace();

		}

	}
}
