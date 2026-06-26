package com.portal.model;

public class Company {
    private String email;
    private String name;
    private String password;
    private String contact;
    private int minPercentage;

    public Company(String email, String name, String password, String contact, int minPercentage) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.contact = contact;
        this.minPercentage = minPercentage;
    }

    // Getters
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public String getContact() { return contact; }
    public int getMinPercentage() { return minPercentage; }
}