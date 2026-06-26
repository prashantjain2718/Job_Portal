package com.portal.dao;

import com.portal.db.DBConnection;
import com.portal.model.Company;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO {

    public void registerCompany(Company c) throws SQLException {
        String sql = "INSERT INTO company (email_id, name, password, contact_no, percentage) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getEmail());
            ps.setString(2, c.getName());
            ps.setString(3, c.getPassword());
            ps.setString(4, c.getContact());
            ps.setInt(5, c.getMinPercentage());
            ps.executeUpdate();
        }
    }
    
    public boolean validateLogin(String email, String password) throws SQLException {
        String sql = "SELECT * FROM company WHERE email_id = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public Company getCompanyByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM company WHERE email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Company(
                        rs.getString("email_id"),
                        rs.getString("name"),
                        rs.getString("password"),
                        rs.getString("contact_no"),
                        rs.getInt("percentage")
                    );
                }
            }
        }
        return null;
    }

    public List<Company> getAllCompanies() throws SQLException {
        List<Company> list = new ArrayList<>();
        String sql = "SELECT * FROM company";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Company(
                    rs.getString("email_id"),
                    rs.getString("name"),
                    rs.getString("password"),
                    rs.getString("contact_no"),
                    rs.getInt("percentage")
                ));
            }
        }
        return list;
    }

    public void updateCompany(Company c) throws SQLException {
        String sql = "UPDATE company SET name = ?, password = ?, contact_no = ?, percentage = ? WHERE email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getPassword());
            ps.setString(3, c.getContact());
            ps.setInt(4, c.getMinPercentage());
            ps.setString(5, c.getEmail());
            ps.executeUpdate();
        }
    }
}