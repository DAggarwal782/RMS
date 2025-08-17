package com.company.resourcemanager.service.impl;

import com.company.resourcemanager.dto.request.CreateResourceRequest;
import com.company.resourcemanager.dto.response.ResourceResponse;
import com.company.resourcemanager.entity.Resource;
import com.company.resourcemanager.enums.ResourceType;
import com.company.resourcemanager.exception.InvalidRequestException;
import com.company.resourcemanager.exception.ResourceNotFoundException;
import com.company.resourcemanager.repository.ResourceRepository;
import com.company.resourcemanager.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class ResourceServiceImpl implements ResourceService {
    
    private static final Logger logger = LoggerFactory.getLogger(ResourceServiceImpl.class);
    
    private final ResourceRepository resourceRepository;
    
    @Autowired
    public ResourceServiceImpl(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }
    
    @Override
    public ResourceResponse createResource(CreateResourceRequest request) {
        logger.info("Creating resource: {} of type: {}", request.getResourceName(), request.getResourceType());
        
        Resource resource = new Resource(
            request.getResourceType(),
            request.getResourceName(),
            request.getTotalCount(),
            request.getComments()
        );
        
        Resource savedResource = resourceRepository.save(resource);
        logger.info("Successfully created resource with ID: {}", savedResource.getResourceId());
        
        return mapToResourceResponse(savedResource);
    }
    
    @Override
    @Transactional(readOnly = true)
    public ResourceResponse getResourceById(UUID resourceId) {
        logger.info("Fetching resource with ID: {}", resourceId);
        
        Resource resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> {
                logger.error("Resource not found with ID: {}", resourceId);
                return new ResourceNotFoundException("Resource not found with ID: " + resourceId);
            });
        
        return mapToResourceResponse(resource);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<ResourceResponse> getAllResources(Pageable pageable) {
        logger.info("Fetching all resources with pagination: {}", pageable);
        
        Page<Resource> resources = resourceRepository.findAll(pageable);
        return resources.map(this::mapToResourceResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResourceResponse> getResourcesByType(ResourceType resourceType) {
        logger.info("Fetching resources of type: {}", resourceType);
        
        List<Resource> resources = resourceRepository.findByResourceType(resourceType);
        return resources.stream()
            .map(this::mapToResourceResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResourceResponse> searchResourcesByName(String resourceName) {
        logger.info("Searching resources by name: {}", resourceName);
        
        List<Resource> resources = resourceRepository.findByResourceNameContainingIgnoreCase(resourceName);
        return resources.stream()
            .map(this::mapToResourceResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResourceResponse> getAvailableResources() {
        logger.info("Fetching all available resources");
        
        List<Resource> resources = resourceRepository.findAvailableResources();
        return resources.stream()
            .map(this::mapToResourceResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<ResourceResponse> getAvailableResourcesByType(ResourceType resourceType) {
        logger.info("Fetching available resources of type: {}", resourceType);
        
        List<Resource> resources = resourceRepository.findAvailableResourcesByType(resourceType);
        return resources.stream()
            .map(this::mapToResourceResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    public ResourceResponse updateResource(UUID resourceId, CreateResourceRequest request) {
        logger.info("Updating resource with ID: {}", resourceId);
        
        Resource existingResource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> {
                logger.error("Resource not found with ID: {}", resourceId);
                return new ResourceNotFoundException("Resource not found with ID: " + resourceId);
            });
        
        // Validate that new total count is not less than allocated count
        if (request.getTotalCount() < existingResource.getAllocatedCount()) {
            logger.error("Total count {} cannot be less than allocated count {} for resource ID: {}", 
                request.getTotalCount(), existingResource.getAllocatedCount(), resourceId);
            throw new InvalidRequestException("Total count cannot be less than allocated count");
        }
        
        existingResource.setResourceType(request.getResourceType());
        existingResource.setResourceName(request.getResourceName());
        existingResource.setTotalCount(request.getTotalCount());
        existingResource.setComments(request.getComments());
        
        Resource updatedResource = resourceRepository.save(existingResource);
        logger.info("Successfully updated resource with ID: {}", updatedResource.getResourceId());
        
        return mapToResourceResponse(updatedResource);
    }
    
    @Override
    public void deleteResource(UUID resourceId) {
        logger.info("Deleting resource with ID: {}", resourceId);
        
        Resource resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> {
                logger.error("Resource not found with ID: {}", resourceId);
                return new ResourceNotFoundException("Resource not found with ID: " + resourceId);
            });
        
        // Check if resource has any allocations
        if (resource.getAllocatedCount() > 0) {
            logger.error("Cannot delete resource with ID: {} as it has active allocations", resourceId);
            throw new InvalidRequestException("Cannot delete resource with active allocations");
        }
        
        resourceRepository.deleteById(resourceId);
        logger.info("Successfully deleted resource with ID: {}", resourceId);
    }
    
    @Override
    public void updateResourceAllocation(UUID resourceId, Integer allocationChange) {
        logger.info("Updating resource allocation for ID: {} with change: {}", resourceId, allocationChange);
        
        Resource resource = resourceRepository.findById(resourceId)
            .orElseThrow(() -> {
                logger.error("Resource not found with ID: {}", resourceId);
                return new ResourceNotFoundException("Resource not found with ID: " + resourceId);
            });
        
        Integer newAllocatedCount = resource.getAllocatedCount() + allocationChange;
        
        if (newAllocatedCount < 0) {
            logger.error("Allocated count cannot be negative for resource ID: {}", resourceId);
            throw new InvalidRequestException("Allocated count cannot be negative");
        }
        
        if (newAllocatedCount > resource.getTotalCount()) {
            logger.error("Allocated count {} cannot exceed total count {} for resource ID: {}", 
                newAllocatedCount, resource.getTotalCount(), resourceId);
            throw new InvalidRequestException("Allocated count cannot exceed total count");
        }
        
        resource.setAllocatedCount(newAllocatedCount);
        resourceRepository.save(resource);
        
        logger.info("Successfully updated resource allocation for ID: {} to {}", resourceId, newAllocatedCount);
    }
    
    private ResourceResponse mapToResourceResponse(Resource resource) {
        return new ResourceResponse(
            resource.getResourceId(),
            resource.getResourceType(),
            resource.getResourceName(),
            resource.getTotalCount(),
            resource.getAllocatedCount(),
            resource.getComments(),
            resource.getCreatedAt(),
            resource.getUpdatedAt()
        );
    }
}