package com.portal.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String DB_SERVER_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "job_portal_system";
    private static final String DB_URL = DB_SERVER_URL + DB_NAME;
    private static final String USER = "root";
    private static final String PASS = "root";
    
    private static boolean initialized = false;

    public static synchronized Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database Driver not found", e);
        }
        
        if (!initialized) {
            initializeDatabase();
            initialized = true;
        }
        
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    private static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_SERVER_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
        } catch (SQLException e) {
            System.err.println("Database creation failed: " + e.getMessage());
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS jobseeker ("
                    + "email_id VARCHAR(100) PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "password VARCHAR(100) NOT NULL, "
                    + "contact_no VARCHAR(20), "
                    + "percentage INT"
                    + ")");
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS company ("
                    + "email_id VARCHAR(100) PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "password VARCHAR(100) NOT NULL, "
                    + "contact_no VARCHAR(20), "
                    + "percentage INT"
                    + ")");
            
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS resume ("
                    + "company_email_id VARCHAR(100), "
                    + "jobseeker_email_id VARCHAR(100), "
                    + "PRIMARY KEY (company_email_id, jobseeker_email_id), "
                    + "FOREIGN KEY (company_email_id) REFERENCES company(email_id) ON DELETE CASCADE, "
                    + "FOREIGN KEY (jobseeker_email_id) REFERENCES jobseeker(email_id) ON DELETE CASCADE"
                    + ")");
            
            System.out.println("Database tables initialized.");
        } catch (SQLException e) {
            System.err.println("Tables initialization failed: " + e.getMessage());
        }
    }
}