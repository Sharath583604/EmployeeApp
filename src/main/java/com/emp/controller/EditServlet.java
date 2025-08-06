package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.emp.dao.EmployeeDAO;
import com.emp.dto.Employee;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class EditServlet
 */
@WebServlet("/edit")
public class EditServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
EmployeeDAO dao;
@Override
public void init() throws ServletException {
	dao=new EmployeeDAO();
}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
		boolean isSaved=dao.updateEmployee(e);
		if(isSaved) {
			hs.setAttribute("employee",e);
			request.getRequestDispatcher("home.jsp").include(request, response);
			out.print("<br><br><h1>Update Successfully "+e.getEname()+"<h1>");
		}
	}

}
