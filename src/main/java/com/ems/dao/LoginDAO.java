package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.ems.util.DBConnection;

public class LoginDAO {

    public boolean validate(String username, String password) {

        boolean status = false;	

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Database connection is NULL.");
                return false;
            }
             
            String sql = "SELECT * FROM USERS WHERE username=? AND password=?";
          
            ps = con.prepareStatement(sql);
            

            ps.setString(1, username);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            try {
                if (rs != null)
                    rs.close();
                if (ps != null)
                    ps.close();

                // Don't close the connection here if you are reusing it.
                // If you create a new connection every time, you can also close it.

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return status;
    }
}