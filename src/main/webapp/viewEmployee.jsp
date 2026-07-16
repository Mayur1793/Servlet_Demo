<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>

<head>

<title>Employee List</title>

<%@ include file="common/toaster.jsp" %> 
<script src="JavaScript/viewEmployee.js"></script>
<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css">

 <link rel="stylesheet"
      href="<%=request.getContextPath()%>/CSS/viewEmployee.css">

</head>

<body>

<div class="container">

<div class="top-bar">

    <h2>Employee List</h2>

    <button  id="openPopup">
        + Add Employee
    </button>

</div>

<table>

<thead>

<tr>

<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Mobile</th>
<th>Department</th>
<th>Salary</th>
<th>Action</th>

</tr>

</thead>

<tbody id="employeeTable">

</tbody>

</table>

</div>

 

<div id="popup" class="modal">

    <div class="modal-content">

        <span class="close">&times;</span>

        <iframe
            id="popupFrame"
            src=""
            width="100%"
            height="500">
        </iframe>

    </div>

</div>

</body>

</html>