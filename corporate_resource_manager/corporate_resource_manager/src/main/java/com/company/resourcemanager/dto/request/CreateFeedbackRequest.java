package com.company.resourcemanager.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public class CreateFeedbackRequest {
    
    @NotNull(message = "Request ID is mandatory")
    private UUID requestId;
    
    @Size(max = 2000, message = "Comments must not exceed 2000 characters")
    private String comments;
    
    // Constructors
    public CreateFeedbackRequest() {}
    
    public CreateFeedbackRequest(UUID requestId, String comments) {
        this.requestId = requestId;
        this.comments = comments;
    }
    
    // Getters and Setters
    public UUID getRequestId() { return requestId; }
    public void setRequestId(UUID requestId) { this.requestId = requestId; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}


