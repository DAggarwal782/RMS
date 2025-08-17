package com.company.resourcemanager.dto.request;

import com.company.resourcemanager.enums.ResourceType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateResourceRequest {
    
    @NotNull(message = "Resource type is mandatory")
    private ResourceType resourceType;
    
    @NotBlank(message = "Resource name is mandatory")
    @Size(min = 2, max = 200, message = "Resource name must be between 2 and 200 characters")
    private String resourceName;
    
    @NotNull(message = "Total count is mandatory")
    @Min(value = 1, message = "Total count must be at least 1")
    private Integer totalCount;
    
    @Size(max = 500, message = "Comments must not exceed 500 characters")
    private String comments;
    
    // Constructors
    public CreateResourceRequest() {}
    
    public CreateResourceRequest(ResourceType resourceType, String resourceName, Integer totalCount, String comments) {
        this.resourceType = resourceType;
        this.resourceName = resourceName;
        this.totalCount = totalCount;
        this.comments = comments;
    }
    
    // Getters and Setters
    public ResourceType getResourceType() { return resourceType; }
    public void setResourceType(ResourceType resourceType) { this.resourceType = resourceType; }
    
    public String getResourceName() { return resourceName; }
    public void setResourceName(String resourceName) { this.resourceName = resourceName; }
    
    public Integer getTotalCount() { return totalCount; }
    public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}
