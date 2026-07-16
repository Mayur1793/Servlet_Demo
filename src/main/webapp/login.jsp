<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Employee Management System - Login</title>
<%@ include file="common/toaster.jsp" %>
<script src="JavaScript/login.js"></script>

<link rel="stylesheet"
      href="<%=request.getContextPath()%>/CSS/login.css">
 

</head>

<body>

<div class="container">

<h2 align="center">Login</h2>

<form id="loginForm">

<input
type="text"
name="username"
id="username"
placeholder="Username"
required>

<input
type="password"
name="password"
id="password"
placeholder="Password"
required>

<button type="submit">

Login

</button>

</form>
 

</div>

</body>
</html>