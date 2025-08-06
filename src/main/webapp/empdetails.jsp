<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.emp.dto.*,com.emp.dao.*" isELIgnored="false"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
<%@ include file="header.jsp" %>
  <div class="card shadow">
    <div class="card-body">
      <h3 class="card-title fw-bold mb-4 text-center">Employee Details</h3>
      <table class="table table-hover align-middle table-bordered table-striped">
        <thead class="table-primary">
          <tr>
            <th>Employee ID</th>
            <th>Employee Name</th>
            <th>Designation</th>
            <th>Email</th>
            <th>Company</th>
            <th>Salary</th>
            <th>Password</th>
            <th>Action</th>
          </tr>
        </thead>
   <c:forEach var="e" items="${getall}">
        <tbody>
          <tr>
            <td>${e.eid}</td>
            <td>${e.ename}</td>
            <td>${e.desg}</td>
            <td>${e.email}</td>
            <td>${e.comp}</td>
            <td>${e.sal}</td>
            <td>${e.pass}</td>
            <td>
              <a href="editform.jsp?empid=${e.eid}" class="btn btn-sm btn-warning rounded-pill">Edit</a>
              <a href="Delete?empid=${e.eid}" class="btn btn-sm btn-danger rounded-pill ms-2">Delete</a>
            </td>
          </tr>
        
        </tbody>
        </c:forEach>
      </table>
    </div>
    
  </div>
  <button class="btn btn-secondary rounded-pill mb-3" onclick="history.back()">
  &larr; Back
</button>
</div>
</body>
</html>
