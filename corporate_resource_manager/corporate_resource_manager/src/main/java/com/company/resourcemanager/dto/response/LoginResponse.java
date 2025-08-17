package com.company.resourcemanager.dto.response;

import java.time.LocalDateTime;

public class LoginResponse {
    
    private String token;
    private UserResponse user;
    private LocalDateTime expiresAt;
    private long expiresIn; // seconds
    
    // Constructors
    public LoginResponse() {}
    
    public LoginResponse(String token, UserResponse user, LocalDateTime expiresAt, long expiresIn) {
        this.token = token;
        this.user = user;
        this.expiresAt = expiresAt;
        this.expiresIn = expiresIn;
    }
    
    // Getters and Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }
    
    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
    
    public long getExpiresIn() { return expiresIn; }
    public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }
}