<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Edit Employee</title>

<%@ include file="common/toaster.jsp"%>

<script src="JavaScript/editEmployee.js"></script>

<style>

body{
    font-family:Arial;
    background:#f4f4f4;
}

.container{
    width:500px;
    margin:auto;
    padding:30px;
}

input{
    width:100%;
    height:35px;
    margin-top:12px;
}

button{
    width:100%;
    padding:10px;
    margin-top:20px;
    background:#0d6efd;
    color:white;
    border:none;
    cursor:pointer;
}

</style>

</head>

<body>

<div class="container">

<h2>Edit Employee</h2>

<form id="editEmployeeForm">

<input type="hidden"
id="emp_id">

<input
type="text"
id="emp_name"
placeholder="Employee Name"
required>

<input
type="email"
id="email"
placeholder="Email"
required>

<input
type="number"
id="mobile"
placeholder="Mobile"
required>

<input
type="text"
id="department"
placeholder="Department"
required>

<input
type="number"
id="salary"
placeholder="Salary"
required>

<button>

Update Employee

</button>

</form>

</div>

</body>

</html>