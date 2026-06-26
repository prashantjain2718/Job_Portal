package com.portal.dao;

import com.portal.db.DBConnection;
import com.portal.model.Application;
import com.portal.model.JobSeeker;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {
    
    public void applyForJob(String companyEmail, String seekerEmail) throws SQLException {
        String sql = "INSERT INTO resume (company_email_id, jobseeker_email_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, companyEmail);
            ps.setString(2, seekerEmail);
            ps.executeUpdate();
        }
    }

    public List<JobSeeker> getApplicantsForCompany(String companyEmail) throws SQLException {
        List<JobSeeker> list = new ArrayList<>();
        String sql = "SELECT js.* FROM jobseeker js "
                   + "JOIN resume r ON js.email_id = r.jobseeker_email_id "
                   + "WHERE r.company_email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, companyEmail);
            try (ResultSet rs = ps.executeQuery()) {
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
        }
        return list;
    }

    public List<String> getAppliedCompaniesForSeeker(String seekerEmail) throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT company_email_id FROM resume WHERE jobseeker_email_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, seekerEmail);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString("company_email_id"));
                }
            }
        }
        return list;
    }

    public List<Application> getAllApplications() throws SQLException {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT * FROM resume";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Application(
                    rs.getString("company_email_id"),
                    rs.getString("jobseeker_email_id")
                ));
            }
        }
        return list;
    }
}