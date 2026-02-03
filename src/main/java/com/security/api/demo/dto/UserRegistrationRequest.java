package com.security.api.demo.dto;

import java.util.List;

public class UserRegistrationRequest {
    private String username;
    private String password;
    private List<String> roles; // "USER" or "ADMIN"

    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> role) { this.roles = role; }


}
