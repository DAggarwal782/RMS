package com.company.resourcemanager.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public class FeedbackResponse {
    
    private UUID feedbackId;
    private UUID requestId;
    private String comments;
    private LocalDateTime feedbackAt;
    
    // Constructors
    public FeedbackResponse() {}
    
    public FeedbackResponse(UUID feedbackId, UUID requestId, String comments, LocalDateTime feedbackAt) {
        this.feedbackId = feedbackId;
        this.requestId = requestId;
        this.comments = comments;
        this.feedbackAt = feedbackAt;
    }
    
    // Getters and Setters
    public UUID getFeedbackId() { return feedbackId; }
    public void setFeedbackId(UUID feedbackId) { this.feedbackId = feedbackId; }
    
    public UUID getRequestId() { return requestId; }
    public void setRequestId(UUID requestId) { this.requestId = requestId; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getFeedbackAt() { return feedbackAt; }
    public void setFeedbackAt(LocalDateTime feedbackAt) { this.feedbackAt = feedbackAt; }
}