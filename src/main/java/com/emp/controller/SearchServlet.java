package com.emp.controller;

import java.io.IOException;

import com.emp.dao.EmployeeDAO;
import com.emp.dto.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class SearchServlet
 */
@WebServlet("/search")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       EmployeeDAO dao;
       
	@Override
		public void init() throws ServletException {
			dao=new EmployeeDAO();
		}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		Employee emp=dao.getEmployeeById(id);
		if(emp!=null) {
		request.setAttribute("emp", emp);
		}else {
			request.setAttribute("error", "Employee not found with the id "+id);
		}
		request.getRequestDispatcher("home.jsp").forward(request, response);
	}
	}

	


