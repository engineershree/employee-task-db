package com.employee.taskmanagement.dto;

import com.employee.taskmanagement.entity.Role;

public class LoginResponse {
    
    private String token;
    private String email;
    private String name;
    private Role role;
    private Long employeeId;
    
    // Constructors
    public LoginResponse() {}
    
    public LoginResponse(String token, String email, String name, Role role, Long employeeId) {
        this.token = token;
        this.email = email;
        this.name = name;
        this.role = role;
        this.employeeId = employeeId;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Role getRole() {
        return role;
    }
    
    public void setRole(Role role) {
        this.role = role;
    }
    
    public Long getEmployeeId() {
        return employeeId;
    }
    
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}
