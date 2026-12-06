package com.endava.launchpad;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignupServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	private static final Map<String, String> users = new HashMap<String, String>();
	
	   @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		   
		   try {
			Connection connection = DriverManager.getConnection(
						"jdbc:sqlserver://localhost:1433;databaseName=ServletProject;encrypt=true;trustServerCertificate=true",
						"sa", "Galaxy@123");
		
			String sql = """

					create Table Users(
					email 	VARCHAR(100),
					password VARCHAR(100)
					)""";
			
			String sql2="""
					INSERT INTO Users
					VALUES ('om','123');
					""";
			
			String sql3="""
					SELECT * FROM Users;
					""";
			Statement statement = connection.createStatement();
			
			ResultSet resultSet = statement.executeQuery(sql3);
			while(resultSet.next()) {
				System.out.println(resultSet.getString(1)+" "+resultSet.getString(2));
			}
			
		   } catch (SQLException e) {
				e.printStackTrace();
			}
		   
	        String username = request.getParameter("username");
	        String password = request.getParameter("password");
	        String confirmPassword = request.getParameter("confirmPassword");
	        
	        if(password.equals(confirmPassword)) {
	        	if(users.containsKey(username)){
	        		request.setAttribute("message", "Username already exists!...");
	        		RequestDispatcher dispatcher = request.getRequestDispatcher("error.jsp");
	        		dispatcher.forward(request, response);
	        	}
	        	else {
	        		users.put(username, password);
	        		request.setAttribute("username", username);
	        		RequestDispatcher dispatcher = request.getRequestDispatcher("dashboard.jsp");
	        		dispatcher.forward(request, response);
	        	}
	        }
	        else {
	        	request.setAttribute("message", "Password is not matching!...");
	        	RequestDispatcher dispatcher = request.getRequestDispatcher("error.jsp");
	        	dispatcher.forward(request, response);
	        }
	   }

}
