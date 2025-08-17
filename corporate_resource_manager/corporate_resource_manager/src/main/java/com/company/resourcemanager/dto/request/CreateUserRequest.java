package com.company.resourcemanager.dto.request;

import com.company.resourcemanager.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class CreateUserRequest {
    
    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;
    
    @NotNull(message = "Role is mandatory")
    private Role role;
    
    private UUID reportingTo;
    
    @NotBlank(message = "Password is mandatory")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
    
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;
    
    // Constructors
    public CreateUserRequest() {}
    
    public CreateUserRequest(String name, Role role, UUID reportingTo, String password, String email) {
        this.name = name;
        this.role = role;
        this.reportingTo = reportingTo;
        this.password = password;
        this.email = email;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    
    public UUID getReportingTo() { return reportingTo; }
    public void setReportingTo(UUID reportingTo) { this.reportingTo = reportingTo; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
