package com.company.resourcemanager.service.impl;

import com.company.resourcemanager.dto.request.LoginRequest;
import com.company.resourcemanager.dto.response.LoginResponse;
import com.company.resourcemanager.dto.response.UserResponse;
import com.company.resourcemanager.entity.User;
import com.company.resourcemanager.exception.InvalidRequestException;
import com.company.resourcemanager.exception.ResourceNotFoundException;
import com.company.resourcemanager.repository.UserRepository;
import com.company.resourcemanager.security.JwtUtil;
import com.company.resourcemanager.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);
    
    private final UserRepository userRepository;
   
    private final JwtUtil jwtUtil;
    
    @Autowired
    public AuthServiceImpl(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
       
        this.jwtUtil = jwtUtil;
    }
    
    @Override
    public LoginResponse login(LoginRequest request) {
        logger.info("Attempting login for email: {}", request.getEmail());
        
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> {
                logger.error("User not found with email: {}", request.getEmail());
                return new ResourceNotFoundException("Invalid email or password");
            });
        
        // Simple string comparison instead of BCrypt
        if (!request.getPassword().equals(user.getPassword())) {
            logger.error("Invalid password for email: {}", request.getEmail());
            throw new InvalidRequestException("Invalid email or password");
        }
        
        String token = jwtUtil.generateToken(user.getEmail());
        LocalDateTime expiresAt = LocalDateTime.now().plusSeconds(jwtUtil.getExpirationTime() / 1000);
        
        UserResponse userResponse = mapToUserResponse(user);
        
        logger.info("Successfully logged in user: {}", user.getEmail());
        
        return new LoginResponse(token, userResponse, expiresAt, jwtUtil.getExpirationTime() / 1000);
    }
    
    @Override
    public void logout(String token) {
        logger.info("Logging out user with token");
        jwtUtil.invalidateToken(token);
    }
    
    @Override
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }
    
    @Override
    public String generateToken(String email) {
        return jwtUtil.generateToken(email);
    }
    
    @Override
    public String extractEmailFromToken(String token) {
        return jwtUtil.extractEmailFromToken(token);
    }
    
    private UserResponse mapToUserResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getName(),
            user.getRole(),
            user.getReportingTo(),
            user.getEmail(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
}