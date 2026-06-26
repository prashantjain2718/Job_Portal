package com.portal.model;

public class JobSeeker {
    private String email;
    private String name;
    private String password;
    private String contact;
    private int percentage;

    public JobSeeker(String email, String name, String password, String contact, int percentage) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.contact = contact;
        this.percentage = percentage;
    }

    // Getters
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public String getContact() { return contact; }
    public int getPercentage() { return percentage; }
}