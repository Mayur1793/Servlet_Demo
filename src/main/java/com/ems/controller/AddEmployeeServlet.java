package com.ems.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

/**
 * Servlet implementation class AddEmployeeServlet
 */
@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddEmployeeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	Employee emp= new Employee();
	long mobile = Long.parseLong(request.getParameter("mobile"));
	emp.setEmp_name(request.getParameter("emp_name"));
	emp.setEmail(request.getParameter("email"));
	emp.setMobile(mobile);
	emp.setDepartment(request.getParameter("department"));
	emp.setSalary(Double.parseDouble(request.getParameter("salary")));
	
	EmployeeDAO dao=new EmployeeDAO();
	
	if(dao.addEmployee(emp)) {
		   response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");

		    response.getWriter().write(
		        "{\"status\":\"success\",\"message\":\"Add employee successfully\"}"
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
