package com.assign1.controller;

import com.assign1.model.Registration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Registration reg = new Registration();
		
		reg.setUsername(request.getParameter("username"));
		reg.setPassword(request.getParameter("password"));
		reg.setRetypePassword(request.getParameter("retypePassword"));
		reg.setMobile(request.getParameter("mobile"));
		reg.setEmail(request.getParameter("email"));
		
		response.sendRedirect("Success.jsp");
	}
}
