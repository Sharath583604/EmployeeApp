<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.emp.dao.*,com.emp.dto.*"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
<c:import url="header.jsp"></c:import>
  <div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
      <div class="card shadow p-4">
        <h3 class="text-center fw-bold mb-4">Edit Employee</h3>
        <%
        EmployeeDAO dao=new EmployeeDAO();
        int eid= Integer.parseInt(request.getParameter("empid"));
        Employee emp=dao.getEmployeeById(eid);
        %>
        <form action="edit" method="post">
          <input type="hidden" name="id" value="<%=emp.getEid()%>" />
          <div class="mb-3">
            <input type="text" name="ename" class="form-control" placeholder="Employee Name" value="<%=emp.getEname()%>" required>
          </div>
          <div class="mb-3">
            <input type="text" name="des" class="form-control" placeholder="Designation" value="<%= emp.getDesg()%>" required>
          </div>
          <div class="mb-3">
            <input type="number" name="sal" class="form-control" placeholder="Salary" value="<%= emp.getSal()%>" required>
          </div>
          <div class="mb-3">
            <input type="email" name="email" class="form-control" placeholder="Email" value="<%= emp.getEmail()%>" required>
          </div>
          <div class="mb-3">
            <input type="text" name="comp" class="form-control" placeholder="Company" value="<%= emp.getComp()%>" required>
          </div>
          <div class="mb-4">
            <input type="password" name="pass" class="form-control" placeholder="Password" value="<%=emp.getPass()%>" required>
          </div>
          <button type="submit" class="btn btn-primary w-100 rounded-pill fw-semibold">Submit</button>
        </form>
      </div>
      
      
    </div>
    
  </div>
  <button class="btn btn-secondary rounded-pill mb-3" onclick="history.back()">
  &larr; Back
</button>
</div>

</body>
</html>
