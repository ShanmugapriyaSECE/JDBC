package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Demo {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3306/eea";
        String username = "root";
        String password = "Priya_2006";

        // Step 1: Load driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Step 2: Connect to DB
        conn = DriverManager.getConnection(url, username, password);

        if (conn != null) {
            System.out.println("Connection Established");

            // Step 3: Create table
            Statement stmt = conn.createStatement();
            String sql = "CREATE TABLE IF NOT EXISTS aimlclass ("
                       + "name VARCHAR(20), "
                       + "regno VARCHAR(10) PRIMARY KEY)";
            stmt.executeUpdate(sql);

            System.out.println("Table 'aimlclass' created successfully!");
        } else {
            System.out.println("Connection not Established");
        }

        // Step 4: Close connection
        conn.close();
    }
}
