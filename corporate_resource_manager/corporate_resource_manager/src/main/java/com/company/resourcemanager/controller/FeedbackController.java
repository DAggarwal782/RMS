package com.company.resourcemanager.controller;

import com.company.resourcemanager.dto.request.CreateFeedbackRequest;
import com.company.resourcemanager.dto.response.FeedbackResponse;
import com.company.resourcemanager.service.FeedbackService;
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
@RequestMapping("/feedback")
@CrossOrigin(origins = "http://localhost:4200")
public class FeedbackController {
    
    private static final Logger logger = LoggerFactory.getLogger(FeedbackController.class);
    
    private final FeedbackService feedbackService;
    
    @Autowired
    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }
    
    @PostMapping
    public ResponseEntity<FeedbackResponse> createFeedback(@Valid @RequestBody CreateFeedbackRequest request) {
        logger.info("REST request to create feedback for request: {}", request.getRequestId());
        
        FeedbackResponse response = feedbackService.createFeedback(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FeedbackResponse> getFeedbackById(@PathVariable UUID id) {
        logger.info("REST request to get feedback by ID: {}", id);
        
        FeedbackResponse response = feedbackService.getFeedbackById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/request/{requestId}")
    public ResponseEntity<FeedbackResponse> getFeedbackByRequestId(@PathVariable UUID requestId) {
        logger.info("REST request to get feedback by request ID: {}", requestId);
        
        FeedbackResponse response = feedbackService.getFeedbackByRequestId(requestId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<FeedbackResponse>> getAllFeedback(@PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to get all feedback with pagination: {}", pageable);
        
        Page<FeedbackResponse> response = feedbackService.getAllFeedback(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<Page<FeedbackResponse>> getFeedbackByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @PageableDefault(size = 10) Pageable pageable) {
        
        logger.info("REST request to get feedback between {} and {}", startDate, endDate);
        
        Page<FeedbackResponse> response = feedbackService.getFeedbackByDateRange(startDate, endDate, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FeedbackResponse>> getFeedbackByUserId(@PathVariable UUID userId) {
        logger.info("REST request to get feedback by user ID: {}", userId);
        
        List<FeedbackResponse> response = feedbackService.getFeedbackByUserId(userId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/resource/{resourceId}")
    public ResponseEntity<List<FeedbackResponse>> getFeedbackByResourceId(@PathVariable UUID resourceId) {
        logger.info("REST request to get feedback by resource ID: {}", resourceId);
        
        List<FeedbackResponse> response = feedbackService.getFeedbackByResourceId(resourceId);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<FeedbackResponse> updateFeedback(@PathVariable UUID id,
                                                          @Valid @RequestBody CreateFeedbackRequest request) {
        logger.info("REST request to update feedback with ID: {}", id);
        
        FeedbackResponse response = feedbackService.updateFeedback(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable UUID id) {
        logger.info("REST request to delete feedback with ID: {}", id);
        
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/exists/request/{requestId}")
    public ResponseEntity<Boolean> existsByRequestId(@PathVariable UUID requestId) {
        logger.info("REST request to check if feedback exists for request: {}", requestId);
        
        boolean exists = feedbackService.existsByRequestId(requestId);
        return ResponseEntity.ok(exists);
    }
}