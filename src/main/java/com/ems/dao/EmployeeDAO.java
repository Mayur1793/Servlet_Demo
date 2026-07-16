package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

public class EmployeeDAO {
	
	public boolean addEmployee(Employee emp) {
		boolean status= false;
		
		try {
			Connection con=DBConnection.getConnection();
			String sql= "INSERT INTO EMPLOYEE (EMP_NAME, EMAIL, MOBILE, DEPARTMENT, SALARY) VALUES (?, ?, ?, ?, ?)";
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1, emp.getEmp_name());
			ps.setString(2, emp.getEmail());
			ps.setLong(3, emp.getMobile());
			ps.setString(4, emp.getDepartment());
			ps.setDouble(5, emp.getSalary());
			
			int i=ps.executeUpdate();
			
			if(i>0) {
				status= true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return status;
	}
	
	public Employee getEmployeeById(int id) {

	    Employee emp = null;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM EMPLOYEE WHERE EMP_ID=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            emp = new Employee();

	            emp.setEmp_id(rs.getInt("EMP_ID"));
	            emp.setEmp_name(rs.getString("EMP_NAME"));
	            emp.setEmail(rs.getString("EMAIL"));
	            emp.setMobile(rs.getLong("MOBILE"));
	            emp.setDepartment(rs.getString("DEPARTMENT"));
	            emp.setSalary(rs.getDouble("SALARY"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return emp;
	}
	
	public boolean updateEmployee(Employee emp){

	    boolean status=false;

	    try{

	        Connection con=DBConnection.getConnection();

	        String sql="UPDATE EMPLOYEE SET EMP_NAME=?,EMAIL=?,MOBILE=?,DEPARTMENT=?,SALARY=? WHERE EMP_ID=?";

	        PreparedStatement ps=con.prepareStatement(sql);

	        ps.setString(1,emp.getEmp_name());
	        ps.setString(2,emp.getEmail());
	        ps.setLong(3,emp.getMobile());
	        ps.setString(4,emp.getDepartment());
	        ps.setDouble(5,emp.getSalary());
	        ps.setInt(6,emp.getEmp_id());

	        if(ps.executeUpdate()>0){

	            status=true;

	        }

	    }catch(Exception e){

	        e.printStackTrace();

	    }

	    return status;

	}
	
	public boolean deleteEmployee(int id) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM EMPLOYEE WHERE EMP_ID=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        int row = ps.executeUpdate();

	        if (row > 0) {
	            status = true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public List<Employee> getAllEmployees(){

	    List<Employee> list = new ArrayList<>();

	    try{

	        Connection con = DBConnection.getConnection();

	        String sql="SELECT * FROM EMPLOYEE ORDER BY EMP_ID";

	        PreparedStatement ps=con.prepareStatement(sql);

	        ResultSet rs=ps.executeQuery();

	        while(rs.next()){

	            Employee emp=new Employee();
	            emp.setEmp_id(rs.getInt("EMP_ID"));
	            emp.setEmp_name(rs.getString("EMP_NAME"));
	            emp.setEmail(rs.getString("EMAIL"));
	            emp.setMobile(rs.getLong("MOBILE"));
	            emp.setDepartment(rs.getString("DEPARTMENT"));
	            emp.setSalary(rs.getDouble("SALARY"));

	            list.add(emp);

	        }

	    }catch(Exception e){

	        e.printStackTrace();

	    }

	    return list;

	}

}
