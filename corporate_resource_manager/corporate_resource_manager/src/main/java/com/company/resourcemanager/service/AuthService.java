package com.company.resourcemanager.service;

import com.company.resourcemanager.dto.request.LoginRequest;
import com.company.resourcemanager.dto.response.LoginResponse;

public interface AuthService {
    
    LoginResponse login(LoginRequest request);
    
    void logout(String token);
    
    boolean validateToken(String token);
    
    String generateToken(String email);
    
    String extractEmailFromToken(String token);
}