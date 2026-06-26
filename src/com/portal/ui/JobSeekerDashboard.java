package com.portal.ui;

import com.portal.dao.ApplicationDAO;
import com.portal.dao.CompanyDAO;
import com.portal.dao.JobSeekerDAO;
import com.portal.model.Company;
import com.portal.model.JobSeeker;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JobSeekerDashboard extends javax.swing.JFrame {

    private String seekerEmail;
    private JobSeeker seeker;
    private JobSeekerDAO jobSeekerDAO;
    private CompanyDAO companyDAO;
    private ApplicationDAO applicationDAO;

    public JobSeekerDashboard() {
        initComponents();
    }

    public JobSeekerDashboard(String email) {
        this.seekerEmail = email;
        this.jobSeekerDAO = new JobSeekerDAO();
        this.companyDAO = new CompanyDAO();
        this.applicationDAO = new ApplicationDAO();
        initComponents();
        loadData();
    }

    public void loadData() {
        try {
            seeker = jobSeekerDAO.getJobSeekerByEmail(seekerEmail);
            if (seeker == null) {
                JOptionPane.showMessageDialog(this, "User profile not found.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            lblWelcome.setText("Welcome, " + seeker.getName() + " (" + seeker.getEmail() + ")");
            lblContact.setText("Contact: " + seeker.getContact());
            lblScore.setText("Academic Score: " + seeker.getPercentage() + "%");
            
            refreshTable();
        } catch (SQLException ex) {
            Logger.getLogger(JobSeekerDashboard.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void refreshTable() {
        try {
            List<Company> companies = companyDAO.getAllCompanies();
            List<String> appliedEmails = applicationDAO.getAppliedCompaniesForSeeker(seekerEmail);
            
            DefaultTableModel model = (DefaultTableModel) tblCompanies.getModel();
            model.setRowCount(0);
            
            for (Company c : companies) {
                boolean isEligible = seeker.getPercentage() >= c.getMinPercentage();
                boolean isApplied = appliedEmails.contains(c.getEmail());
                
                model.addRow(new Object[]{
                    c.getName(),
                    c.getEmail(),
                    c.getContact(),
                    c.getMinPercentage() + "%",
                    isEligible ? "Eligible" : "Ineligible",
                    isApplied ? "Applied" : "Not Applied"
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading jobs: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblWelcome = new javax.swing.JLabel();
        lblContact = new javax.swing.JLabel();
        lblScore = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCompanies = new javax.swing.JTable();
        btnApply = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnEditProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Job Seeker Dashboard");

        lblWelcome.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        lblWelcome.setText("Welcome, Job Seeker");

        lblContact.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lblContact.setText("Contact: ---");

        lblScore.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lblScore.setText("Academic Score: ---");

        tblCompanies.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Company Name", "Email", "Contact", "Criteria %", "Eligibility", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblCompanies);

        btnApply.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        btnApply.setText("Apply Selected Job");
        btnApply.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplyActionPerformed(evt);
            }
        });

        btnRefresh.setText("Refresh List");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnEditProfile.setText("Edit Profile");
        btnEditProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditProfileActionPerformed(evt);
            }
        });

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblScore, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblContact, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnApply, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblWelcome)
                    .addComponent(lblScore))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblContact)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnApply, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditProfile, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new MainScreen().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        refreshTable();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnEditProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditProfileActionPerformed
        new EditJobSeekerProfile(this, seekerEmail).setVisible(true);
    }//GEN-LAST:event_btnEditProfileActionPerformed

    private void btnApplyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplyActionPerformed
        int row = tblCompanies.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a company from the list.", "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String companyName = tblCompanies.getValueAt(row, 0).toString();
        String companyEmail = tblCompanies.getValueAt(row, 1).toString();
        String eligibility = tblCompanies.getValueAt(row, 4).toString();
        String status = tblCompanies.getValueAt(row, 5).toString();
        
        if ("Ineligible".equals(eligibility)) {
            JOptionPane.showMessageDialog(this, "You do not meet the academic criteria for " + companyName + ".", "Eligibility Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if ("Applied".equals(status)) {
            JOptionPane.showMessageDialog(this, "You have already applied to " + companyName + ".", "Duplicate Application", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            applicationDAO.applyForJob(companyEmail, seekerEmail);
            JOptionPane.showMessageDialog(this, "Successfully applied to " + companyName + "!", "Application Submitted", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error while applying: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnApplyActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JobSeekerDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApply;
    private javax.swing.JButton btnEditProfile;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblScore;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JTable tblCompanies;
    // End of variables declaration//GEN-END:variables
}
