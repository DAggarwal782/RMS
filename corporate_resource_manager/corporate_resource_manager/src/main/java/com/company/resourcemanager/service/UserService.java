package com.company.resourcemanager.service;

import com.company.resourcemanager.dto.request.CreateUserRequest;
import com.company.resourcemanager.dto.response.UserResponse;
import com.company.resourcemanager.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface UserService {
    
    UserResponse createUser(CreateUserRequest request);
    
    UserResponse getUserById(UUID id);
    
    UserResponse getUserByEmail(String email);
    
    Page<UserResponse> getAllUsers(Pageable pageable);
    
    List<UserResponse> getUsersByRole(Role role);
    
    List<UserResponse> getUsersByReportingManager(UUID managerId);
    
    Page<UserResponse> searchUsersByName(String name, Pageable pageable);
    
    UserResponse updateUser(UUID id, CreateUserRequest request);
    
    void deleteUser(UUID id);
    
    boolean existsByEmail(String email);
}