package com.company.resourcemanager.controller;

import com.company.resourcemanager.dto.request.CreateUserRequest;
import com.company.resourcemanager.dto.response.UserResponse;
import com.company.resourcemanager.enums.Role;
import com.company.resourcemanager.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    private final UserService userService;
    
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        logger.info("REST request to create user with email: {}", request.getEmail());
        
        UserResponse response = userService.createUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        logger.info("REST request to get user by ID: {}", id);
        
        UserResponse response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> getUserByEmail(@PathVariable String email) {
        logger.info("REST request to get user by email: {}", email);
        
        UserResponse response = userService.getUserByEmail(email);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<UserResponse>> getAllUsers(@PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to get all users with pagination: {}", pageable);
        
        Page<UserResponse> response = userService.getAllUsers(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserResponse>> getUsersByRole(@PathVariable Role role) {
        logger.info("REST request to get users by role: {}", role);
        
        List<UserResponse> response = userService.getUsersByRole(role);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/reporting-to/{managerId}")
    public ResponseEntity<List<UserResponse>> getUsersByReportingManager(@PathVariable UUID managerId) {
        logger.info("REST request to get users reporting to manager: {}", managerId);
        
        List<UserResponse> response = userService.getUsersByReportingManager(managerId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Page<UserResponse>> searchUsersByName(@RequestParam String name,
                                                               @PageableDefault(size = 10) Pageable pageable) {
        logger.info("REST request to search users by name: {}", name);
        
        Page<UserResponse> response = userService.searchUsersByName(name, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable UUID id,
                                                  @Valid @RequestBody CreateUserRequest request) {
        logger.info("REST request to update user with ID: {}", id);
        
        UserResponse response = userService.updateUser(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        logger.info("REST request to delete user with ID: {}", id);
        
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/exists")
    public ResponseEntity<Boolean> existsByEmail(@RequestParam String email) {
        logger.info("REST request to check if user exists with email: {}", email);
        
        boolean exists = userService.existsByEmail(email);
        return ResponseEntity.ok(exists);
    }
}
