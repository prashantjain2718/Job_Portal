package com.portal.dao;

import com.portal.db.DBConnection;
import com.portal.model.JobSeeker;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobSeekerDAO {
    
    public void registerJobSeeker(JobSeeker js) throws SQLException {
        String sql = "INSERT INTO jobseeker (email_id, name, password, contact_no, percentage) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, js.getEmail());
            ps.setString(2, js.getName());
            ps.setString(3, js.getPassword());
            ps.setString(4, js.getContact());
            ps.setInt(5, js.getPercentage());
            ps.executeUpdate();
        }
    }

    public boolean validateLogin(String email, String password) throws SQLException {
        String sql = "SELECT * FROM jobseeker WHERE email_id = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public JobSeeker getJobSeekerByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM jobseeker WHERE email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new JobSeeker(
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

    public List<JobSeeker> getAllJobSeekers() throws SQLException {
        List<JobSeeker> list = new ArrayList<>();
        String sql = "SELECT * FROM jobseeker";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new JobSeeker(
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

    public void updateJobSeeker(JobSeeker js) throws SQLException {
        String sql = "UPDATE jobseeker SET name = ?, password = ?, contact_no = ?, percentage = ? WHERE email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, js.getName());
            ps.setString(2, js.getPassword());
            ps.setString(3, js.getContact());
            ps.setInt(4, js.getPercentage());
            ps.setString(5, js.getEmail());
            ps.executeUpdate();
        }
    }
}