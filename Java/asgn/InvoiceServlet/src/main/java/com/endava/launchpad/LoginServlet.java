package com.endava.launchpad;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try (Connection connection = DBUtil.getConnection()) {
			String query = "SELECT username FROM Users WHERE email = ? AND password = ?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, email);
			preparedStatement.setString(2, password);
			ResultSet resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				HttpSession session = request.getSession();
				session.setAttribute("userId", resultSet.getString(1));
				response.sendRedirect("dashboard.html");
			} else {
				response.getWriter().write("Invalid credentials.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().write("Error during login.");
		}
	}
}
