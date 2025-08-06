<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.emp.dto.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Employee</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
<%@ include file="header.jsp" %>
  <div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
      <div class="card shadow p-4">
        <h3 class="text-center fw-bold mb-4">Employee Registration</h3>
        <form action="register" method="post">
        <div class="mb-3">
            <input type="text" name="id" class="form-control" placeholder="Employee ID" required>
          </div>
          <div class="mb-3">
            <input type="text" name="ename" class="form-control" placeholder="Employee Name" required>
          </div>
          <div class="mb-3">
            <input type="text" name="des" class="form-control" placeholder="Designation" required>
          </div>
          <div class="mb-3">
            <input type="number" name="sal" class="form-control" placeholder="Salary" required>
          </div>
          <div class="mb-3">
            <input type="email" name="email" class="form-control" placeholder="Email" required>
          </div>
          <div class="mb-3">
            <input type="text" name="comp" class="form-control" placeholder="Company" required>
          </div>
          <div class="mb-4">
            <input type="password" name="pass" class="form-control" placeholder="Password" required>
          </div>
          <button type="submit" class="btn btn-primary w-100 rounded-pill fw-semibold">Register</button>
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
