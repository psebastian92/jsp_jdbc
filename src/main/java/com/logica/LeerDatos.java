package com.logica;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.logica.ConexionBD;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LeerDatos
 */
@WebServlet("/LeerDatos")
public class LeerDatos extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	

		try (Connection conexion = ConexionBD.obtenerConexion()) {
			try (Statement statement = conexion.createStatement()) {

				// Consulta para ver qué hay en la base de datos
				String sql = "SELECT idEstudiante, nombre, apellido, curso, calificacion FROM datosestudiantes";

				try (ResultSet conjuntoResultados = statement.executeQuery(sql)) {

					// Enviar los resultados a la JSP
					request.setAttribute("conjuntoResultados", conjuntoResultados);
					request.getRequestDispatcher("vistas/PaginaLeerDatos.jsp").forward(request, response);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response); // Reutilizamos la lógica de doGet
	}
}
