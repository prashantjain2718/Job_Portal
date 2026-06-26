package com.portal.model;

public class Application {
    private String companyEmail;
    private String jobSeekerEmail;

    public Application(String companyEmail, String jobSeekerEmail) {
        this.companyEmail = companyEmail;
        this.jobSeekerEmail = jobSeekerEmail;
    }

    // Getters
    public String getCompanyEmail() { return companyEmail; }
    public String getJobSeekerEmail() { return jobSeekerEmail; }
}