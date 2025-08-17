package com.company.resourcemanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "feedback")
public class Feedback {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "feedback_id")
    private UUID feedbackId;
    
    @NotNull(message = "Request ID is mandatory")
    @Column(name = "request_id", nullable = false, unique = true)
    private UUID requestId;
    
    @Size(max = 2000, message = "Comments must not exceed 2000 characters")
    @Column(name = "comments", length = 2000)
    private String comments;
    
    @CreationTimestamp
    @Column(name = "feedback_at", nullable = false, updatable = false)
    private LocalDateTime feedbackAt;
    
    // Relationships
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", insertable = false, updatable = false)
    private Request request;
    
    // Constructors
    public Feedback() {}
    
    public Feedback(UUID requestId, String comments) {
        this.requestId = requestId;
        this.comments = comments;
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
    
    public Request getRequest() { return request; }
    public void setRequest(Request request) { this.request = request; }
}