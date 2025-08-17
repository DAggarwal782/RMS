package com.company.resourcemanager.entity;

import com.company.resourcemanager.enums.ResourceType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "resources")
public class Resource {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "resource_id")
    private UUID resourceId;
    
    @NotNull(message = "Resource type is mandatory")
    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", nullable = false)
    private ResourceType resourceType;
    
    @NotBlank(message = "Resource name is mandatory")
    @Size(min = 2, max = 200, message = "Resource name must be between 2 and 200 characters")
    @Column(name = "resource_name", nullable = false, length = 200)
    private String resourceName;
    
    @Column(name = "total_count", nullable = false)
    private Integer totalCount = 1;
    
    @Column(name = "allocated_count", nullable = false)
    private Integer allocatedCount = 0;
    
    @Size(max = 500, message = "Comments must not exceed 500 characters")
    @Column(name = "comments", length = 500)
    private String comments;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "resource", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Request> requests;
    
    // Constructors
    public Resource() {}
    
    public Resource(ResourceType resourceType, String resourceName, Integer totalCount, String comments) {
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.totalCount = totalCount;
        this.comments = comments;
    }
    
    // Getters and Setters
    public UUID getResourceId() { return resourceId; }
    public void setResourceId(UUID resourceId) { this.resourceId = resourceId; }
    
    public ResourceType getResourceType() { return resourceType; }
    public void setResourceType(ResourceType resourceType) { this.resourceType = resourceType; }
    
    public String getResourceName() { return resourceName; }
    public void setResourceName(String resourceName) { this.resourceName = resourceName; }
    
    public Integer getTotalCount() { return totalCount; }
    public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }
    
    public Integer getAllocatedCount() { return allocatedCount; }
    public void setAllocatedCount(Integer allocatedCount) { this.allocatedCount = allocatedCount; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<Request> getRequests() { return requests; }
    public void setRequests(List<Request> requests) { this.requests = requests; }
    
    // Business method
    public Integer getAvailableCount() {
        return totalCount - allocatedCount;
    }
}