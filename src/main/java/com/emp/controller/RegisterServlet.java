package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.emp.dao.EmployeeDAO;
import com.emp.dto.*;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
		private EmployeeDAO dao;
		
		@Override
			public void init() throws ServletException {
				dao=new EmployeeDAO();
			}
		
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = response.getWriter();
		int eid = Integer.parseInt(request.getParameter("id"));
		String ename = request.getParameter("ename");
		String des = request.getParameter("des");
		double sal = Double.parseDouble(request.getParameter("sal"));
		String email = request.getParameter("email");
		String comp = request.getParameter("comp");
		String pass = request.getParameter("pass");
		Employee e = new Employee();
		HttpSession hs = (HttpSession) request.getSession();
		e.setEid(eid);
		e.setEname(ename);
		e.setEmail(email);
		e.setSal(sal);
		e.setDesg(des);
		e.setComp(comp);
		e.setPass(pass);
		boolean isSaved=dao.saveEmployee(e);
		if(isSaved) {
			hs.setAttribute("employee",e);
			
			request.getRequestDispatcher("home.jsp").include(request, response);
			out.print("<br><br><h1>Registration Successfully "+e.getEname()+"<h1>");
		}
		
		

		

	}

}
