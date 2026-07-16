package com.ems.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

 
@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet extends HttpServlet{

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException{

        Employee emp=new Employee();

        emp.setEmp_id(Integer.parseInt(request.getParameter("emp_id")));
        emp.setEmp_name(request.getParameter("emp_name"));
        emp.setEmail(request.getParameter("email"));
        emp.setMobile(Long.parseLong(request.getParameter("mobile")));
        emp.setDepartment(request.getParameter("department"));
        emp.setSalary(Double.parseDouble(request.getParameter("salary")));

        EmployeeDAO dao=new EmployeeDAO();

        if(dao.updateEmployee(emp)) {
 		   response.setContentType("application/json");
 		    response.setCharacterEncoding("UTF-8");

 		    response.getWriter().write(
 		        "{\"status\":\"success\",\"message\":\"Updated employee successfully\"}"
 		    );
 	}else {
 		 response.setContentType("application/json");
 		    response.setCharacterEncoding("UTF-8");

 		    response.getWriter().write(
 		        "{\"status\":\"failed\",\"message\":\"Something is wrong\"}"
 		    );
 	}

    }

}
