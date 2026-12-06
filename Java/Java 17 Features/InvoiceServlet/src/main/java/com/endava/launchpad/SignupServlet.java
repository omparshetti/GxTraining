package com.endava.launchpad;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignupServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("userEmail");
		String password = request.getParameter("password");
		String username = request.getParameter("username");

		
			System.out.println(email+" email");
			System.out.println(password+" password");
			System.out.println(username+" username");
		try (Connection connection = DBUtil.getConnection()) {

//			Class.forName("com.mysql.jdbc.Driver");
			String query = "INSERT INTO Users (username, password, email) VALUES (?, ?, ?)";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			preparedStatement.setString(3, email);
			preparedStatement.executeUpdate();
			request.getRequestDispatcher("login.html").forward(request, response);

		} catch (SQLException e) {
			e.printStackTrace();
			response.getWriter().write("Error during signup.");
		}
	}
}
