package com.ems.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.google.gson.Gson;

@WebServlet("/getEmployee")
public class GetEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        EmployeeDAO dao = new EmployeeDAO();

        Employee emp = dao.getEmployeeById(id);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String json = "{"
                + "\"emp_id\":" + emp.getEmp_id() + ","
                + "\"emp_name\":\"" + emp.getEmp_name() + "\","
                + "\"email\":\"" + emp.getEmail() + "\","
                + "\"mobile\":" + emp.getMobile() + ","
                + "\"department\":\"" + emp.getDepartment() + "\","
                + "\"salary\":" + emp.getSalary()
                + "}";

        response.getWriter().print(json);
    }
}
