package com.portal.ui;

import com.portal.dao.ApplicationDAO;
import com.portal.dao.CompanyDAO;
import com.portal.dao.JobSeekerDAO;
import com.portal.model.Application;
import com.portal.model.Company;
import com.portal.model.JobSeeker;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends javax.swing.JFrame {

    private JobSeekerDAO jobSeekerDAO;
    private CompanyDAO companyDAO;
    private ApplicationDAO applicationDAO;
    private int currentView = 1; // 1 = Seekers, 2 = Companies, 3 = Applications

    public AdminDashboard() {
        jobSeekerDAO = new JobSeekerDAO();
        companyDAO = new CompanyDAO();
        applicationDAO = new ApplicationDAO();
        initComponents();
        showJobSeekers();
    }

    private void showJobSeekers() {
        currentView = 1;
        lblTitle.setText("Admin Dashboard - Job Seekers");
        
        DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Full Name", "Email ID", "Contact No", "Percentage"}
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tblAdminData.setModel(model);

        try {
            List<JobSeeker> list = jobSeekerDAO.getAllJobSeekers();
            for (JobSeeker js : list) {
                model.addRow(new Object[]{
                    js.getName(),
                    js.getEmail(),
                    js.getContact(),
                    js.getPercentage() + "%"
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading job seekers: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showCompanies() {
        currentView = 2;
        lblTitle.setText("Admin Dashboard - Companies");

        DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Company Name", "Email ID", "Contact No", "Min Criteria %"}
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tblAdminData.setModel(model);

        try {
            List<Company> list = companyDAO.getAllCompanies();
            for (Company c : list) {
                model.addRow(new Object[]{
                    c.getName(),
                    c.getEmail(),
                    c.getContact(),
                    c.getMinPercentage() + "%"
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading companies: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showApplications() {
        currentView = 3;
        lblTitle.setText("Admin Dashboard - Applications");

        DefaultTableModel model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Seeker Name", "Seeker Email", "Company Name", "Company Email", "Eligibility"}
        ) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tblAdminData.setModel(model);

        try {
            List<Application> list = applicationDAO.getAllApplications();
            for (Application app : list) {
                JobSeeker js = jobSeekerDAO.getJobSeekerByEmail(app.getJobSeekerEmail());
                Company c = companyDAO.getCompanyByEmail(app.getCompanyEmail());

                if (js != null && c != null) {
                    boolean eligible = js.getPercentage() >= c.getMinPercentage();
                    model.addRow(new Object[]{
                        js.getName(),
                        js.getEmail(),
                        c.getName(),
                        c.getEmail(),
                        eligible ? "Eligible" : "Ineligible"
                    });
                } else {
                    model.addRow(new Object[]{
                        "Unknown (" + app.getJobSeekerEmail() + ")",
                        app.getJobSeekerEmail(),
                        "Unknown (" + app.getCompanyEmail() + ")",
                        app.getCompanyEmail(),
                        "N/A"
                    });
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading applications: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshData() {
        if (currentView == 1) {
            showJobSeekers();
        } else if (currentView == 2) {
            showCompanies();
        } else {
            showApplications();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        btnSeekers = new javax.swing.JButton();
        btnCompanies = new javax.swing.JButton();
        btnApplications = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAdminData = new javax.swing.JTable();
        btnRefresh = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin Dashboard");

        lblTitle.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblTitle.setText("Admin Dashboard");

        btnSeekers.setText("Job Seekers");
        btnSeekers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeekersActionPerformed(evt);
            }
        });

        btnCompanies.setText("Companies");
        btnCompanies.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompaniesActionPerformed(evt);
            }
        });

        btnApplications.setText("Applications");
        btnApplications.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplicationsActionPerformed(evt);
            }
        });

        tblAdminData.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Column 1", "Column 2", "Column 3", "Column 4"
            }
        ));
        jScrollPane1.setViewportView(tblAdminData);

        btnRefresh.setText("Refresh Table");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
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
                        .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSeekers)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCompanies)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnApplications))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(btnSeekers)
                    .addComponent(btnCompanies)
                    .addComponent(btnApplications))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        refreshData();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnSeekersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeekersActionPerformed
        showJobSeekers();
    }//GEN-LAST:event_btnSeekersActionPerformed

    private void btnCompaniesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompaniesActionPerformed
        showCompanies();
    }//GEN-LAST:event_btnCompaniesActionPerformed

    private void btnApplicationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplicationsActionPerformed
        showApplications();
    }//GEN-LAST:event_btnApplicationsActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApplications;
    private javax.swing.JButton btnCompanies;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSeekers;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblAdminData;
    // End of variables declaration//GEN-END:variables
}
