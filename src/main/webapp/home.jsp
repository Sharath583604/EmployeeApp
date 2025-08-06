
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Employee Application</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
  <div class="card shadow p-5">
    <h1 class="text-center fw-bold mb-4 text-primary">Employee Application</h1>
    <p class="text-center mb-4 text-muted">
      Welcome to your central dashboard. Here you can register employees, view all records, search for employee data, and manage accounts efficiently.
    </p>

    <div class="row mb-5">
      <div class="col-md-6 mb-3">
        <div class="card border-info shadow-sm h-100">
          <div class="card-body text-center">
            <h5 class="card-title fw-bold">Register Employees</h5>
            <p class="card-text">Add new employees to your company records quickly and securely.</p>
            <a href="register.jsp" class="btn btn-primary rounded-pill px-4 fw-semibold">Go to Registration</a>
          </div>
        </div>
      </div>
      <div class="col-md-6 mb-3">
        <div class="card border-success shadow-sm h-100">
          <div class="card-body text-center">
            <h5 class="card-title fw-bold">View Employee List</h5>
            <p class="card-text">See all registered employees, edit their data, or remove records as needed.</p>
            <a href="view" class="btn btn-success rounded-pill px-4 fw-semibold">Show All Employees</a>
          </div>
        </div>
      </div>
    </div>

    <form action="search" method="get" class="d-flex justify-content-center gap-2 mb-4">
      <input type="text" name="id" class="form-control w-25" placeholder="Enter Employee ID" required>
      <input type="submit" value="Search" class="btn btn-info rounded-pill fw-semibold text-white">
    </form>

    <div>
      
     <c:if test="${emp!=null}">
      <div class="alert alert-success text-center">
        <strong>ID:</strong> ${emp.eid} ||
        <strong>Name:</strong> ${emp.ename} ||
        <strong>Designation:</strong> ${emp.desg} ||
        <strong>Email:</strong> ${emp.email} ||
        <strong>Company:</strong> ${emp.comp} ||
        <strong>Salary:</strong>${emp.sal}
      </div>
      </c:if>
      
      <c:if test="${error!=null}">
      <div class="alert alert-danger text-center">
       <p>${error}</p>  
      </div>
      </c:if>
    </div>

    <hr class="my-4">

    <div class="text-center text-muted small">
      <p>
        <strong>Need help?</strong> Contact your HR administrator or IT support.<br>
        &copy; 2025 Employee Application. All rights reserved.
      </p>
    </div>
  </div>
</div>
</body>
</html>
