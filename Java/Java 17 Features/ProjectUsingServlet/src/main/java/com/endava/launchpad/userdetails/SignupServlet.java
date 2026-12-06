package com.endava.launchpad.userdetails;

import java.io.IOException;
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
