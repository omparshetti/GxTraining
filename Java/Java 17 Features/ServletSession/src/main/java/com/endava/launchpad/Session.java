package com.endava.launchpad;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Session extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	
	@Override
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
		
		@SuppressWarnings("unused")
		HttpSession session = arg0.getSession();
		arg1.sendRedirect(getServletInfo());
	}
	
	@Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		
		PrintWriter writer = arg1.getWriter();
		
		int rollNo = 26;
		
		Cookie cookie[] = ((HttpServletRequest) arg0).getCookies();
		
		for(Cookie cookie2 : cookie) {
			if(cookie2.getName().equals("rollNo")) {
				rollNo = Integer.parseInt(cookie2.getValue());
			}
		}
		
		writer.println("Hello from second servlet rollNo is : " + rollNo);
		
		
	}
}
