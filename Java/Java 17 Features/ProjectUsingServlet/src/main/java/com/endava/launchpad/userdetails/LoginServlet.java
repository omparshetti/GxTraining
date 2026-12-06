package com.endava.launchpad.userdetails;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	private static final Map<String, String> user = new HashMap<String, String>();
	
	static{
		user.put("om","123");
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		if(user.containsKey(username) && user.get(username).equals(password)) {
			HttpSession session = req.getSession();
			session.setAttribute("username", username);
			
			resp.sendRedirect("dashboard.jsp");
		}
		else {
			req.setAttribute("message","Invalid user credentials...");
			RequestDispatcher dispatcher = req.getRequestDispatcher("error.jsp");
			dispatcher.forward(req, resp);
		}
	}
}
