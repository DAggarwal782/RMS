package com.company.resourcemanager.service.impl;

import com.company.resourcemanager.dto.request.CreateFeedbackRequest;
import com.company.resourcemanager.dto.response.FeedbackResponse;
import com.company.resourcemanager.entity.Feedback;
import com.company.resourcemanager.exception.DuplicateResourceException;
import com.company.resourcemanager.exception.ResourceNotFoundException;
import com.company.resourcemanager.repository.FeedbackRepository;
import com.company.resourcemanager.repository.RequestRepository;
import com.company.resourcemanager.service.FeedbackService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class FeedbackServiceImpl implements FeedbackService {
    
    private static final Logger logger = LoggerFactory.getLogger(FeedbackServiceImpl.class);
    
    private final FeedbackRepository feedbackRepository;
    private final RequestRepository requestRepository;
    
    @Autowired
    public FeedbackServiceImpl(FeedbackRepository feedbackRepository, RequestRepository requestRepository) {
        this.feedbackRepository = feedbackRepository;
        this.requestRepository = requestRepository;
    }
    
    @Override
    public FeedbackResponse createFeedback(CreateFeedbackRequest request) {
        logger.info("Creating feedback for request ID: {}", request.getRequestId());
        
        // Validate request exists
        if (!requestRepository.existsById(request.getRequestId())) {
            logger.error("Request not found with ID: {}", request.getRequestId());
            throw new ResourceNotFoundException("Request not found with ID: " + request.getRequestId());
        }
        
        // Check if feedback already exists for this request
        if (feedbackRepository.existsByRequestId(request.getRequestId())) {
            logger.error("Feedback already exists for request ID: {}", request.getRequestId());
            throw new DuplicateResourceException("Feedback already exists for request ID: " + request.getRequestId());
        }
        
        Feedback feedback = new Feedback(request.getRequestId(), request.getComments());
        Feedback savedFeedback = feedbackRepository.save(feedback);
        
        logger.info("Successfully created feedback with ID: {}", savedFeedback.getFeedbackId());
        
        return mapToFeedbackResponse(savedFeedback);
    }
    
    @Override
    @Transactional(readOnly = true)
    public FeedbackResponse getFeedbackById(UUID feedbackId) {
        logger.info("Fetching feedback with ID: {}", feedbackId);
        
        Feedback feedback = feedbackRepository.findById(feedbackId)
            .orElseThrow(() -> {
                logger.error("Feedback not found with ID: {}", feedbackId);
                return new ResourceNotFoundException("Feedback not found with ID: " + feedbackId);
            });
        
        return mapToFeedbackResponse(feedback);
    }
    
    @Override
    @Transactional(readOnly = true)
    public FeedbackResponse getFeedbackByRequestId(UUID requestId) {
        logger.info("Fetching feedback for request ID: {}", requestId);
        
        Feedback feedback = feedbackRepository.findByRequestId(requestId)
            .orElseThrow(() -> {
                logger.error("Feedback not found for request ID: {}", requestId);
                return new ResourceNotFoundException("Feedback not found for request ID: " + requestId);
            });
        
        return mapToFeedbackResponse(feedback);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<FeedbackResponse> getAllFeedback(Pageable pageable) {
        logger.info("Fetching all feedback with pagination: {}", pageable);
        
        Page<Feedback> feedback = feedbackRepository.findAll(pageable);
        return feedback.map(this::mapToFeedbackResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<FeedbackResponse> getFeedbackByDateRange(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable) {
        logger.info("Fetching feedback between {} and {}", startDate, endDate);
        
        Page<Feedback> feedback = feedbackRepository.findByFeedbackAtBetween(startDate, endDate, pageable);
        return feedback.map(this::mapToFeedbackResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FeedbackResponse> getFeedbackByUserId(UUID userId) {
        logger.info("Fetching feedback for user ID: {}", userId);
        
        List<Feedback> feedback = feedbackRepository.findFeedbackByUserId(userId);
        return feedback.stream()
            .map(this::mapToFeedbackResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FeedbackResponse> getFeedbackByResourceId(UUID resourceId) {
        logger.info("Fetching feedback for resource ID: {}", resourceId);
        
        List<Feedback> feedback = feedbackRepository.findFeedbackByResourceId(resourceId);
        return feedback.stream()
            .map(this::mapToFeedbackResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    public FeedbackResponse updateFeedback(UUID feedbackId, CreateFeedbackRequest request) {
        logger.info("Updating feedback with ID: {}", feedbackId);
        
        Feedback existingFeedback = feedbackRepository.findById(feedbackId)
            .orElseThrow(() -> {
                logger.error("Feedback not found with ID: {}", feedbackId);
                return new ResourceNotFoundException("Feedback not found with ID: " + feedbackId);
            });
        
        existingFeedback.setComments(request.getComments());
        Feedback updatedFeedback = feedbackRepository.save(existingFeedback);
        
        logger.info("Successfully updated feedback with ID: {}", updatedFeedback.getFeedbackId());
        
        return mapToFeedbackResponse(updatedFeedback);
    }
    
    @Override
    public void deleteFeedback(UUID feedbackId) {
        logger.info("Deleting feedback with ID: {}", feedbackId);
        
        if (!feedbackRepository.existsById(feedbackId)) {
            logger.error("Feedback not found with ID: {}", feedbackId);
            throw new ResourceNotFoundException("Feedback not found with ID: " + feedbackId);
        }
        
        feedbackRepository.deleteById(feedbackId);
        logger.info("Successfully deleted feedback with ID: {}", feedbackId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByRequestId(UUID requestId) {
        return feedbackRepository.existsByRequestId(requestId);
    }
    
    private FeedbackResponse mapToFeedbackResponse(Feedback feedback) {
        return new FeedbackResponse(
            feedback.getFeedbackId(),
            feedback.getRequestId(),
            feedback.getComments(),
            feedback.getFeedbackAt()
        );
    }
}