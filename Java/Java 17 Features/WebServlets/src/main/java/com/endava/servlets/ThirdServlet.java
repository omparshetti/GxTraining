package com.endava.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/third")
public class ThirdServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("Processing doGet request by third servlet.");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String message = req.getParameter("message");
		System.out.println("doPost Method is called");
		
		System.out.println("Message : " + message);
		
		
		// sending data to browser- jsp
		
		resp.setContentType("text/html");
		PrintWriter writer = resp.getWriter();
		
		writer.print("<h1>Form Submitted</h1>");

		Date date = new Date(); 
				
		writer.print("""
					<h2>Message : %s</h2>
					<h3>Date : %s</h3>
				
				""".formatted(message,date));
		
	}

	@Override
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
		System.out.println("Message : " );
	}
	
	
}
