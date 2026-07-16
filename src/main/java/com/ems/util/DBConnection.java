package com.ems.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("oracle.jdbc.OracleDriver");

                con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521/XEPDB1",
                        "SERVLET_DEMO",
                        "demo123");

                System.out.println("Database Connected Successfully");
                System.out.println("Connected User : " + con.getMetaData().getUserName());

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}