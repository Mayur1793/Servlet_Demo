<%@ page language="java" contentType="text/html;charset=UTF-8"%> 
<%
if(session.getAttribute("username")==null){

response.sendRedirect("login.jsp");

}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Employee</title>
<%@ include file="common/toaster.jsp" %>
<script src="JavaScript/addEmployee.js"></script>
 
 <link rel="stylesheet"
      href="<%=request.getContextPath()%>/CSS/addEmployee.css">

</head>

<body>



<div class="container">

<h2>Add Employee</h2>

<form id="employeeForm">
<input type="hidden" id="emp_id" name="emp_id">
<input
type="text"
id="emp_name"
name="emp_name"
placeholder="Employee Name"
required>

<input
type="email"
id="email"
name="email"
placeholder="Email"
required>

<input
type="number"
id="mobile"
name="mobile"
placeholder="Mobile Number"
required>

<input
type="text"
id="department"
name="department"
placeholder="Department"
required>

<input
type="number"
id="salary"
name="salary"
placeholder="Salary"
required>

<button type="submit">

Add Employee

</button>

</form>

</div>

</body>

</html>