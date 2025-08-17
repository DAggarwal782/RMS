package com.company.resourcemanager.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class CreateRequestRequest {
    
    @NotNull(message = "Requested by user ID is mandatory")
    private UUID requestedBy;
    
    @NotNull(message = "Resource ID is mandatory")
    private UUID resourceId;
    
    @NotNull(message = "Employee ID is mandatory")
    private UUID employeeId;
    
    @Size(max = 1000, message = "Comments must not exceed 1000 characters")
    private String comments;
    
    @Future(message = "Request duration start must be in the future")
    private LocalDateTime requestDurationStart;
    
    @Future(message = "Request duration end must be in the future")
    private LocalDateTime requestDurationEnd;
    
    // Constructors
    public CreateRequestRequest() {}
    
    public CreateRequestRequest(UUID requestedBy, UUID resourceId, UUID employeeId, String comments, 
                               LocalDateTime requestDurationStart, LocalDateTime requestDurationEnd) {
        this.requestedBy = requestedBy;
        this.resourceId = resourceId;
        this.employeeId = employeeId;
        this.comments = comments;
        this.requestDurationStart = requestDurationStart;
        this.requestDurationEnd = requestDurationEnd;
    }
    
    // Getters and Setters
    public UUID getRequestedBy() { return requestedBy; }
    public void setRequestedBy(UUID requestedBy) { this.requestedBy = requestedBy; }
    
    public UUID getResourceId() { return resourceId; }
    public void setResourceId(UUID resourceId) { this.resourceId = resourceId; }
    
    public UUID getEmployeeId() { return employeeId; }
    public void setEmployeeId(UUID employeeId) { this.employeeId = employeeId; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getRequestDurationStart() { return requestDurationStart; }
    public void setRequestDurationStart(LocalDateTime requestDurationStart) { 
        this.requestDurationStart = requestDurationStart; 
    }
    
    public LocalDateTime getRequestDurationEnd() { return requestDurationEnd; }
    public void setRequestDurationEnd(LocalDateTime requestDurationEnd) { 
        this.requestDurationEnd = requestDurationEnd; 
    }
}