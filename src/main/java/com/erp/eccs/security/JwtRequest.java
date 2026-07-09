package com.erp.eccs.security;

public class JwtRequest {
    private String staffId;
    private String password;

    // Getters and setters


    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
