package com.company.resourcemanager.service;

import com.company.resourcemanager.dto.request.CreateResourceRequest;
import com.company.resourcemanager.dto.response.ResourceResponse;
import com.company.resourcemanager.enums.ResourceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ResourceService {
    
    ResourceResponse createResource(CreateResourceRequest request);
    
    ResourceResponse getResourceById(UUID resourceId);
    
    Page<ResourceResponse> getAllResources(Pageable pageable);
    
    List<ResourceResponse> getResourcesByType(ResourceType resourceType);
    
    List<ResourceResponse> searchResourcesByName(String resourceName);
    
    List<ResourceResponse> getAvailableResources();
    
    List<ResourceResponse> getAvailableResourcesByType(ResourceType resourceType);
    
    ResourceResponse updateResource(UUID resourceId, CreateResourceRequest request);
    
    void deleteResource(UUID resourceId);
    
    void updateResourceAllocation(UUID resourceId, Integer allocationChange);
}