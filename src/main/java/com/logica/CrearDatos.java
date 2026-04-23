package com.logica;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.logica.ConexionBD;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CrearDatos
 */
@WebServlet("/CrearDatos")
public class CrearDatos extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Obtener datos del formulario en index
		// dentro de getParameter, cada parametro debe ser igual a los atributos "name"
		// de las etiquetas input del formulario
		String nombreRecibido = request.getParameter("nombre");
		String apellidoRecibido = request.getParameter("apellido");
		String cursoRecibido = request.getParameter("curso");
		String califString = request.getParameter("calificacion");
		int calificacionRecibida = 0;

		// Ver datos recibidos del formulario en pantalla de Eclipse
		System.out.println("Nombre: " + nombreRecibido);
		System.out.println("Apellido: " + apellidoRecibido);
		System.out.println("Curso: " + cursoRecibido);
		System.out.println("Calificacion: " + califString);

		// Controlar que no hayan llegado datos vacios
		if (nombreRecibido == null || nombreRecibido.trim().isEmpty() || apellidoRecibido == null
				|| apellidoRecibido.trim().isEmpty() || cursoRecibido == null || cursoRecibido.trim().isEmpty()
				|| califString == null || califString.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Todos los campos son obligatorios.");
			return;
		}

		// Verificar si se envio un numero entero desd
		try {
			// Intentamos convertir la cadena a un entero
			calificacionRecibida = Integer.parseInt(califString);

			// Validamos si la calificación está fuera del rango permitido
			if (calificacionRecibida < 0 || calificacionRecibida > 10) {
				throw new Exception(); // Excepción personalizada
			}

		} catch (NumberFormatException e) {
			// Error si la entrada no es un número entero
			request.setAttribute("errorCalificacion", "La calificacion debe ser un número entero.");
			request.getRequestDispatcher("/vistas/index.jsp").forward(request, response);
			return;
		} catch (Exception e) {
			// Error si la calificación está fuera del rango 0-10
			request.setAttribute("errorCalificacion", "La calificacion debe estar entre 0 y 10.");
			request.getRequestDispatcher("/vistas/index.jsp").forward(request, response);
			return;
		}

		// Insertar datos en la base de datos
		try (Connection conexion = ConexionBD.obtenerConexion()) {
			String sql = "INSERT INTO datosestudiantes (nombre, apellido, curso, calificacion) VALUES (?, ?, ?,?)";
			try (PreparedStatement statement = conexion.prepareStatement(sql)) {
				statement.setString(1, nombreRecibido);
				statement.setString(2, apellidoRecibido);
				statement.setString(3, cursoRecibido);
				statement.setInt(4, calificacionRecibida);

				int filasAfectadas = statement.executeUpdate();
				if (filasAfectadas > 0) {
					request.setAttribute("mensajeExito", "¡Datos guardados correctamente!");
					request.getRequestDispatcher("/vistas/index.jsp").forward(request, response); // Redirige de
					// éxito
				} else {
					response.sendRedirect(request.getContextPath() + "/vistas/error.jsp"); // Redirige a una página de
																							// error
				}

			}
		} catch (SQLException e) {
			e.printStackTrace();

		}
	}

}
