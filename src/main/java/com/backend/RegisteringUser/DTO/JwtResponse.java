package com.backend.RegisteringUser.DTO;

import com.backend.RegisteringUser.Enum.Role;
import com.backend.RegisteringUser.Enum.UserType;

public class JwtResponse {
    
    private String token;
    private String type = "Bearer";
    private String email;
    private String fullName;
    private Role role;
    private UserType userType;
    
    // Constructors
    public JwtResponse() {
    }
    
    public JwtResponse(String token, String email, String fullName, Role role, UserType userType) {
        this.token = token;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.userType = userType;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public Role getRole() {
        return role;
    }
    
    public void setRole(Role role) {
        this.role = role;
    }
    
    public UserType getUserType() {
        return userType;
    }
    
    public void setUserType(UserType userType) {
        this.userType = userType;
    }
    
    @Override
    public String toString() {
        return "JwtResponse{" +
                "email='" + email + '\'' +
                ", fullName='" + fullName + '\'' +
                ", role=" + role +
                ", userType=" + userType +
                '}';
    }
}
