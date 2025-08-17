package com.company.resourcemanager.service.impl;

import com.company.resourcemanager.dto.request.CreateUserRequest;
import com.company.resourcemanager.dto.response.UserResponse;
import com.company.resourcemanager.entity.User;
import com.company.resourcemanager.enums.Role;
import com.company.resourcemanager.exception.DuplicateResourceException;
import com.company.resourcemanager.exception.ResourceNotFoundException;
import com.company.resourcemanager.repository.UserRepository;
import com.company.resourcemanager.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    
    private final UserRepository userRepository;
   
    
    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
       
    }
    
    @Override
    public UserResponse createUser(CreateUserRequest request) {
        logger.info("Creating user with email: {}", request.getEmail());
        
        if (userRepository.existsByEmail(request.getEmail())) {
            logger.error("User with email {} already exists", request.getEmail());
            throw new DuplicateResourceException("User with email " + request.getEmail() + " already exists");
        }
        
        User user = new User(
            request.getName(),
            request.getRole(),
            request.getReportingTo(),
            request.getPassword(), // Store password as plain text
            request.getEmail()
        );
        
        User savedUser = userRepository.save(user);
        logger.info("Successfully created user with ID: {}", savedUser.getId());
        
        return mapToUserResponse(savedUser);
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        logger.info("Fetching user with ID: {}", id);
        
        User user = userRepository.findById(id)
            .orElseThrow(() -> {
                logger.error("User not found with ID: {}", id);
                return new ResourceNotFoundException("User not found with ID: " + id);
            });
        
        return mapToUserResponse(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {
        logger.info("Fetching user with email: {}", email);
        
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> {
                logger.error("User not found with email: {}", email);
                return new ResourceNotFoundException("User not found with email: " + email);
            });
        
        return mapToUserResponse(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        logger.info("Fetching all users with pagination: {}", pageable);
        
        Page<User> users = userRepository.findAll(pageable);
        return users.map(this::mapToUserResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByRole(Role role) {
        logger.info("Fetching users with role: {}", role);
        
        List<User> users = userRepository.findByRole(role);
        return users.stream()
            .map(this::mapToUserResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByReportingManager(UUID managerId) {
        logger.info("Fetching users reporting to manager ID: {}", managerId);
        
        List<User> users = userRepository.findByReportingTo(managerId);
        return users.stream()
            .map(this::mapToUserResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> searchUsersByName(String name, Pageable pageable) {
        logger.info("Searching users by name: {} with pagination: {}", name, pageable);
        
        Page<User> users = userRepository.findByNameContainingIgnoreCase(name, pageable);
        return users.map(this::mapToUserResponse);
    }
    
    @Override
    public UserResponse updateUser(UUID id, CreateUserRequest request) {
        logger.info("Updating user with ID: {}", id);
        
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> {
                logger.error("User not found with ID: {}", id);
                return new ResourceNotFoundException("User not found with ID: " + id);
            });
        
        // Check for email duplication if email is being changed
        if (!existingUser.getEmail().equals(request.getEmail()) && 
            userRepository.existsByEmail(request.getEmail())) {
            logger.error("User with email {} already exists", request.getEmail());
            throw new DuplicateResourceException("User with email " + request.getEmail() + " already exists");
        }
        
        existingUser.setName(request.getName());
        existingUser.setRole(request.getRole());
        existingUser.setReportingTo(request.getReportingTo());
        existingUser.setPassword(request.getPassword()); // Store as plain text
        existingUser.setEmail(request.getEmail());
        
        User updatedUser = userRepository.save(existingUser);
        logger.info("Successfully updated user with ID: {}", updatedUser.getId());
        
        return mapToUserResponse(updatedUser);
    }
    
    @Override
    public void deleteUser(UUID id) {
        logger.info("Deleting user with ID: {}", id);
        
        if (!userRepository.existsById(id)) {
            logger.error("User not found with ID: {}", id);
            throw new ResourceNotFoundException("User not found with ID: " + id);
        }
        
        userRepository.deleteById(id);
        logger.info("Successfully deleted user with ID: {}", id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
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