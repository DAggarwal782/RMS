package com.company.resourcemanager.dto.response;

import com.company.resourcemanager.enums.ResourceType;

import java.time.LocalDateTime;
import java.util.UUID;

public class ResourceResponse {
    
    private UUID resourceId;
    private ResourceType resourceType;
    private String resourceName;
    private Integer totalCount;
    private Integer allocatedCount;
    private Integer availableCount;
    private String comments;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Constructors
    public ResourceResponse() {}
    
    public ResourceResponse(UUID resourceId, ResourceType resourceType, String resourceName, 
                           Integer totalCount, Integer allocatedCount, String comments,
                           LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.resourceId = resourceId;
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.totalCount = totalCount;
        this.allocatedCount = allocatedCount;
        this.availableCount = totalCount - allocatedCount;
        this.comments = comments;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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
    
    public Integer getAvailableCount() { return availableCount; }
    public void setAvailableCount(Integer availableCount) { this.availableCount = availableCount; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}