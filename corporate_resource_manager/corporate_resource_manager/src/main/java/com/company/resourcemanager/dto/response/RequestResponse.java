package com.company.resourcemanager.dto.response;

import com.company.resourcemanager.enums.RequestStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class RequestResponse {
    
    private UUID requestId;
    private UUID requestedBy;
    private String requestedByName;
    private UUID resourceId;
    private String resourceName;
    private UUID employeeId;
    private String employeeName;
    private String comments;
    private LocalDateTime requestDurationStart;
    private LocalDateTime requestDurationEnd;
    private LocalDateTime requestedAt;
    private RequestStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructors
    public RequestResponse() {}
    
    public RequestResponse(UUID requestId, UUID requestedBy, String requestedByName,
                          UUID resourceId, String resourceName, UUID employeeId, String employeeName,
                          String comments, LocalDateTime requestDurationStart, LocalDateTime requestDurationEnd,
                          LocalDateTime requestedAt, RequestStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.requestId = requestId;
        this.requestedBy = requestedBy;
        this.requestedByName = requestedByName;
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.comments = comments;
        this.requestDurationStart = requestDurationStart;
        this.requestDurationEnd = requestDurationEnd;
        this.requestedAt = requestedAt;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    // Getters and Setters
    public UUID getRequestId() { return requestId; }
    public void setRequestId(UUID requestId) { this.requestId = requestId; }
    
    public UUID getRequestedBy() { return requestedBy; }
    public void setRequestedBy(UUID requestedBy) { this.requestedBy = requestedBy; }
    
    public String getRequestedByName() { return requestedByName; }
    public void setRequestedByName(String requestedByName) { this.requestedByName = requestedByName; }
    
    public UUID getResourceId() { return resourceId; }
    public void setResourceId(UUID resourceId) { this.resourceId = resourceId; }
    
    public String getResourceName() { return resourceName; }
    public void setResourceName(String resourceName) { this.resourceName = resourceName; }
    
    public UUID getEmployeeId() { return employeeId; }
    public void setEmployeeId(UUID employeeId) { this.employeeId = employeeId; }
    
    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
    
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
    
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
