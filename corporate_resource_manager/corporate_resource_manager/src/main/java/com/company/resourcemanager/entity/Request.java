package com.company.resourcemanager.entity;

import com.company.resourcemanager.enums.RequestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "requests")
public class Request {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "request_id")
    private UUID requestId;
    
    @NotNull(message = "Requested by user ID is mandatory")
    @Column(name = "requested_by", nullable = false)
    private UUID requestedBy;
    
    @NotNull(message = "Resource ID is mandatory")
    @Column(name = "resource_id", nullable = false)
    private UUID resourceId;
    
    @NotNull(message = "Employee ID is mandatory")
    @Column(name = "employee_id", nullable = false)
    private UUID employeeId;
    
    @Size(max = 1000, message = "Comments must not exceed 1000 characters")
    @Column(name = "comments", length = 1000)
    private String comments;
    
    @Column(name = "request_duration_start")
    private LocalDateTime requestDurationStart;
    
    @Column(name = "request_duration_end")
    private LocalDateTime requestDurationEnd;
    
    @Column(name = "requested_at")
    private LocalDateTime requestedAt;
    
    @NotNull(message = "Status is mandatory")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RequestStatus status = RequestStatus.PENDING;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requested_by", insertable = false, updatable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id", insertable = false, updatable = false)
    private Resource resource;
    
    @OneToOne(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Feedback feedback;
    
    // Constructors
    public Request() {}
    
    public Request(UUID requestedBy, UUID resourceId, UUID employeeId, String comments, 
                   LocalDateTime requestDurationStart, LocalDateTime requestDurationEnd) {
        this.requestedBy = requestedBy;
        this.resourceId = resourceId;
        this.employeeId = employeeId;
        this.comments = comments;
        this.requestDurationStart = requestDurationStart;
        this.requestDurationEnd = requestDurationEnd;
        this.requestedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public UUID getRequestId() { return requestId; }
    public void setRequestId(UUID requestId) { this.requestId = requestId; }
    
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
    
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public void setRequestedAt(LocalDateTime requestedAt) { this.requestedAt = requestedAt; }
    
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Resource getResource() { return resource; }
    public void setResource(Resource resource) { this.resource = resource; }
    
    public Feedback getFeedback() { return feedback; }
    public void setFeedback(Feedback feedback) { this.feedback = feedback; }
}
