package com.company.resourcemanager.controller;

import com.company.resourcemanager.dto.request.CreateResourceRequest;
import com.company.resourcemanager.dto.response.ResourceResponse;
import com.company.resourcemanager.enums.ResourceType;
import com.company.resourcemanager.service.ResourceService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/resources")
@CrossOrigin(origins = "http://localhost:4200")

public class ResourceController {
    
    private static final Logger logger = LoggerFactory.getLogger(ResourceController.class);
    
    private final ResourceService resourceService;
    
    @Autowired
    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }
    
    @PostMapping
    public ResponseEntity<ResourceResponse> createResource(@Valid @RequestBody CreateResourceRequest request) {
        logger.info("REST request to create resource: {}", request.getResourceName());
        
        ResourceResponse response = resourceService.createResource(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResourceResponse> getResourceById(@PathVariable UUID id) {
        logger.info("REST request to get resource by ID: {}", id);
        
        ResourceResponse response = resourceService.getResourceById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<ResourceResponse>> getAllResources(@PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to get all resources with pagination: {}", pageable);
        
        Page<ResourceResponse> response = resourceService.getAllResources(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<ResourceResponse>> getResourcesByType(@PathVariable ResourceType type) {
        logger.info("REST request to get resources by type: {}", type);
        
        List<ResourceResponse> response = resourceService.getResourcesByType(type);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<ResourceResponse>> searchResourcesByName(@RequestParam String name) {
        logger.info("REST request to search resources by name: {}", name);
        
        List<ResourceResponse> response = resourceService.searchResourcesByName(name);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<ResourceResponse>> getAvailableResources() {
        logger.info("REST request to get all available resources");
        
        List<ResourceResponse> response = resourceService.getAvailableResources();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/available/type/{type}")
    public ResponseEntity<List<ResourceResponse>> getAvailableResourcesByType(@PathVariable ResourceType type) {
        logger.info("REST request to get available resources by type: {}", type);
        
        List<ResourceResponse> response = resourceService.getAvailableResourcesByType(type);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResourceResponse> updateResource(@PathVariable UUID id,
                                                          @Valid @RequestBody CreateResourceRequest request) {
        logger.info("REST request to update resource with ID: {}", id);
        
        ResourceResponse response = resourceService.updateResource(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable UUID id) {
        logger.info("REST request to delete resource with ID: {}", id);
        
        resourceService.deleteResource(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/allocation")
    public ResponseEntity<Void> updateResourceAllocation(@PathVariable UUID id,
                                                         @RequestParam Integer change) {
        logger.info("REST request to update resource allocation for ID: {} with change: {}", id, change);
        
        resourceService.updateResourceAllocation(id, change);
        return ResponseEntity.ok().build();
    }
}