package com.company.resourcemanager.controller;

import com.company.resourcemanager.dto.request.CreateRequestRequest;
import com.company.resourcemanager.dto.response.RequestResponse;
import com.company.resourcemanager.enums.RequestStatus;
import com.company.resourcemanager.service.RequestService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/requests")
@CrossOrigin(origins = "http://localhost:4200")
public class RequestController {
    
    private static final Logger logger = LoggerFactory.getLogger(RequestController.class);
    
    private final RequestService requestService;
    
    @Autowired
    public RequestController(RequestService requestService) {
        this.requestService = requestService;
    }
    
    @PostMapping
    public ResponseEntity<RequestResponse> createRequest(@Valid @RequestBody CreateRequestRequest request) {
        logger.info("REST request to create request for resource: {}", request.getResourceId());
        
        RequestResponse response = requestService.createRequest(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<RequestResponse> getRequestById(@PathVariable UUID id) {
        logger.info("REST request to get request by ID: {}", id);
        
        RequestResponse response = requestService.getRequestById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<RequestResponse>> getAllRequests(@PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to get all requests with pagination: {}", pageable);
        
        Page<RequestResponse> response = requestService.getAllRequests(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RequestResponse>> getRequestsByUser(@PathVariable UUID userId) {
        logger.info("REST request to get requests by user: {}", userId);
        
        List<RequestResponse> response = requestService.getRequestsByUser(userId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/resource/{resourceId}")
    public ResponseEntity<List<RequestResponse>> getRequestsByResource(@PathVariable UUID resourceId) {
        logger.info("REST request to get requests by resource: {}", resourceId);
        
        List<RequestResponse> response = requestService.getRequestsByResource(resourceId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<RequestResponse>> getRequestsByEmployee(@PathVariable UUID employeeId) {
        logger.info("REST request to get requests by employee: {}", employeeId);
        
        List<RequestResponse> response = requestService.getRequestsByEmployee(employeeId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<Page<RequestResponse>> getRequestsByStatus(@PathVariable RequestStatus status,
                                                                    @PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to get requests by status: {}", status);
        
        Page<RequestResponse> response = requestService.getRequestsByStatus(status, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<RequestResponse> updateRequestStatus(@PathVariable UUID id,
                                                              @RequestParam RequestStatus status) {
        logger.info("REST request to update request {} to status: {}", id, status);
        
        RequestResponse response = requestService.updateRequestStatus(id, status);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable UUID id) {
        logger.info("REST request to delete request with ID: {}", id);
        
        requestService.deleteRequest(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/status/{status}/date-range")
    public ResponseEntity<List<RequestResponse>> getRequestsByStatusAndDateRange(
            @PathVariable RequestStatus status,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        logger.info("REST request to get requests with status: {} between {} and {}", status, startDate, endDate);
        
        List<RequestResponse> response = requestService.getRequestsByStatusAndDateRange(status, startDate, endDate);
        return ResponseEntity.ok(response);
    }
}