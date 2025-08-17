package com.company.resourcemanager.service;

import com.company.resourcemanager.dto.request.CreateFeedbackRequest;
import com.company.resourcemanager.dto.response.FeedbackResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface FeedbackService {
    
    FeedbackResponse createFeedback(CreateFeedbackRequest request);
    
    FeedbackResponse getFeedbackById(UUID feedbackId);
    
    FeedbackResponse getFeedbackByRequestId(UUID requestId);
    
    Page<FeedbackResponse> getAllFeedback(Pageable pageable);
    
    Page<FeedbackResponse> getFeedbackByDateRange(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);
    
    List<FeedbackResponse> getFeedbackByUserId(UUID userId);
    
    List<FeedbackResponse> getFeedbackByResourceId(UUID resourceId);
    
    FeedbackResponse updateFeedback(UUID feedbackId, CreateFeedbackRequest request);
    
    void deleteFeedback(UUID feedbackId);
    
    boolean existsByRequestId(UUID requestId);
}