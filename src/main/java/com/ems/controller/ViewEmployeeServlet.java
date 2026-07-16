package com.ems.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.google.gson.Gson;

/**
 * Servlet implementation class ViewEmployeeServlet
 */
@WebServlet("/viewEmployee")
public class ViewEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewEmployeeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException{

        EmployeeDAO dao=new EmployeeDAO();

        List<Employee> list=dao.getAllEmployees();

        response.setContentType("application/json");

        StringBuilder json = new StringBuilder();
        json.append("[");
       
        for (int i = 0; i < list.size(); i++) {
        
            Employee e = list.get(i);
       	 System.out.println("list"+e.getEmp_id());
            json.append("{");
            json.append("\"emp_id\":").append(e.getEmp_id()).append(",");
            json.append("\"emp_name\":\"").append(e.getEmp_name()).append("\",");
            json.append("\"email\":\"").append(e.getEmail()).append("\",");
            json.append("\"mobile\":").append(e.getMobile()).append(",");
            json.append("\"department\":\"").append(e.getDepartment()).append("\",");
            json.append("\"salary\":").append(e.getSalary());
            json.append("}");

            if (i < list.size() - 1) {
                json.append(",");
            }
        }

        json.append("]");

        response.getWriter().print(json.toString());

    }

}
