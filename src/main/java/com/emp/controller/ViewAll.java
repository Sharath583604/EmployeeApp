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
 * Servlet implementation class ViewAll
 */
@WebServlet("/view")
public class ViewAll extends HttpServlet {
	private static final long serialVersionUID = 1L;
       EmployeeDAO dao;
   @Override
	public void init() throws ServletException {
		dao=new EmployeeDAO();
		
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("getall",dao.getAllEmployee());
		request.getRequestDispatcher("empdetails.jsp").forward(request, response);
	}

}
