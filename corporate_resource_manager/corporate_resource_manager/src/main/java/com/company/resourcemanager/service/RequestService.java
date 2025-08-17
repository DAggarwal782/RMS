package com.company.resourcemanager.service;

import com.company.resourcemanager.dto.request.CreateRequestRequest;
import com.company.resourcemanager.dto.response.RequestResponse;
import com.company.resourcemanager.enums.RequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface RequestService {
    
    RequestResponse createRequest(CreateRequestRequest request);
    
    RequestResponse getRequestById(UUID requestId);
    
    Page<RequestResponse> getAllRequests(Pageable pageable);
    
    List<RequestResponse> getRequestsByUser(UUID userId);
    
    List<RequestResponse> getRequestsByResource(UUID resourceId);
    
    List<RequestResponse> getRequestsByEmployee(UUID employeeId);
    
    Page<RequestResponse> getRequestsByStatus(RequestStatus status, Pageable pageable);
    
    RequestResponse updateRequestStatus(UUID requestId, RequestStatus status);
    
    void deleteRequest(UUID requestId);
    
    List<RequestResponse> getRequestsByStatusAndDateRange(RequestStatus status, LocalDateTime startDate, LocalDateTime endDate);
}