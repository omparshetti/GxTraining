package com.endava.launchpad;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addEmployee")
public class Servlet1 extends HttpServlet {

	@Override
	protected void service(HttpServletRequest response, HttpServletResponse request) throws ServletException, IOException {
		
		int age = Integer.parseInt(((ServletRequest) request).getParameter("age"));
		String name = ((ServletRequest) request).getParameter("name");
		
		PrintWriter writer = request.getWriter();
		writer.println("Call reached the servlet");
	}
}
