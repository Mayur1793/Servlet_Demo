package com.ems.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.ems.dao.LoginDAO;

 
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	String username= request.getParameter("username");
    	String password=request.getParameter("password");
    	
    	LoginDAO dao= new LoginDAO();
    	
    	if (dao.validate(username, password)) {

    HttpSession session = request.getSession();
    session.setAttribute("username", username);

    response.setContentType("application/json");
    response.setCharacterEncoding("UTF-8");

    response.getWriter().write(
        "{\"status\":\"success\",\"message\":\"Login Successful\"}"
    );

} else {

    response.setContentType("application/json");
    response.setCharacterEncoding("UTF-8");

    response.getWriter().write(
        "{\"status\":\"failed\",\"message\":\"Invalid Username or Password\"}"
    );
}
	}

}
