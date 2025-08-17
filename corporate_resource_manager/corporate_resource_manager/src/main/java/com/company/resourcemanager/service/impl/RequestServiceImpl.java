package com.company.resourcemanager.service.impl;

import com.company.resourcemanager.dto.request.CreateRequestRequest;
import com.company.resourcemanager.dto.response.RequestResponse;
import com.company.resourcemanager.entity.Request;
import com.company.resourcemanager.entity.Resource;
import com.company.resourcemanager.entity.User;
import com.company.resourcemanager.enums.RequestStatus;
import com.company.resourcemanager.exception.InvalidRequestException;
import com.company.resourcemanager.exception.ResourceNotFoundException;
import com.company.resourcemanager.repository.RequestRepository;
import com.company.resourcemanager.repository.ResourceRepository;
import com.company.resourcemanager.repository.UserRepository;
import com.company.resourcemanager.service.RequestService;
import com.company.resourcemanager.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class RequestServiceImpl implements RequestService {
    
    private static final Logger logger = LoggerFactory.getLogger(RequestServiceImpl.class);
    
    private final RequestRepository requestRepository;
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final ResourceService resourceService;
    
    @Autowired
    public RequestServiceImpl(RequestRepository requestRepository, UserRepository userRepository, 
                             ResourceRepository resourceRepository, ResourceService resourceService) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
        this.resourceService = resourceService;
    }
    
    @Override
    public RequestResponse createRequest(CreateRequestRequest request) {
        logger.info("Creating request for resource ID: {} by user ID: {}", 
            request.getResourceId(), request.getRequestedBy());
        
        // Validate request duration
        if (request.getRequestDurationStart() != null && request.getRequestDurationEnd() != null &&
            request.getRequestDurationEnd().isBefore(request.getRequestDurationStart())) {
            throw new InvalidRequestException("Request end date must be after start date");
        }
        
        // Validate users and resource exist
        validateUsersAndResource(request);
        
        // Check resource availability
        Resource resource = resourceRepository.findById(request.getResourceId()).get();
        if (resource.getAvailableCount() <= 0) {
            logger.error("Resource {} is not available", request.getResourceId());
            throw new InvalidRequestException("Resource is not available");
        }
        
        Request newRequest = new Request(
            request.getRequestedBy(),
            request.getResourceId(),
            request.getEmployeeId(),
            request.getComments(),
            request.getRequestDurationStart(),
            request.getRequestDurationEnd()
        );
        
        Request savedRequest = requestRepository.save(newRequest);
        logger.info("Successfully created request with ID: {}", savedRequest.getRequestId());
        
        return mapToRequestResponse(savedRequest);
    }
    
    @Override
    @Transactional(readOnly = true)
    public RequestResponse getRequestById(UUID requestId) {
        logger.info("Fetching request with ID: {}", requestId);
        
        Request request = requestRepository.findById(requestId)
            .orElseThrow(() -> {
                logger.error("Request not found with ID: {}", requestId);
                return new ResourceNotFoundException("Request not found with ID: " + requestId);
            });
        
        return mapToRequestResponse(request);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<RequestResponse> getAllRequests(Pageable pageable) {
        logger.info("Fetching all requests with pagination: {}", pageable);
        
        Page<Request> requests = requestRepository.findAll(pageable);
        return requests.map(this::mapToRequestResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getRequestsByUser(UUID userId) {
        logger.info("Fetching requests for user ID: {}", userId);
        
        List<Request> requests = requestRepository.findByRequestedBy(userId);
        return requests.stream()
            .map(this::mapToRequestResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getRequestsByResource(UUID resourceId) {
        logger.info("Fetching requests for resource ID: {}", resourceId);
        
        List<Request> requests = requestRepository.findByResourceId(resourceId);
        return requests.stream()
            .map(this::mapToRequestResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getRequestsByEmployee(UUID employeeId) {
        logger.info("Fetching requests for employee ID: {}", employeeId);
        
        List<Request> requests = requestRepository.findByEmployeeId(employeeId);
        return requests.stream()
            .map(this::mapToRequestResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<RequestResponse> getRequestsByStatus(RequestStatus status, Pageable pageable) {
        logger.info("Fetching requests with status: {}", status);
        
        Page<Request> requests = requestRepository.findByStatus(status, pageable);
        return requests.map(this::mapToRequestResponse);
    }
    
    @Override
    public RequestResponse updateRequestStatus(UUID requestId, RequestStatus status) {
        logger.info("Updating request ID: {} to status: {}", requestId, status);
        
        Request request = requestRepository.findById(requestId)
            .orElseThrow(() -> {
                logger.error("Request not found with ID: {}", requestId);
                return new ResourceNotFoundException("Request not found with ID: " + requestId);
            });
        
        RequestStatus oldStatus = request.getStatus();
        request.setStatus(status);
        
        // Handle resource allocation changes based on status changes
        handleResourceAllocation(request, oldStatus, status);
        
        Request updatedRequest = requestRepository.save(request);
        logger.info("Successfully updated request ID: {} to status: {}", requestId, status);
        
        return mapToRequestResponse(updatedRequest);
    }
    
    @Override
    public void deleteRequest(UUID requestId) {
        logger.info("Deleting request with ID: {}", requestId);
        
        Request request = requestRepository.findById(requestId)
            .orElseThrow(() -> {
                logger.error("Request not found with ID: {}", requestId);
                return new ResourceNotFoundException("Request not found with ID: " + requestId);
            });
        
        // If request was approved, free up the resource
        if (request.getStatus() == RequestStatus.APPROVED) {
            resourceService.updateResourceAllocation(request.getResourceId(), -1);
        }
        
        requestRepository.deleteById(requestId);
        logger.info("Successfully deleted request with ID: {}", requestId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RequestResponse> getRequestsByStatusAndDateRange(RequestStatus status, 
                                                                LocalDateTime startDate, 
                                                                LocalDateTime endDate) {
        logger.info("Fetching requests with status: {} between {} and {}", status, startDate, endDate);
        
        List<Request> requests = requestRepository.findByStatusAndDateRange(status, startDate, endDate);
        return requests.stream()
            .map(this::mapToRequestResponse)
            .collect(Collectors.toList());
    }
    
    private void validateUsersAndResource(CreateRequestRequest request) {
        // Validate requester exists
        if (!userRepository.existsById(request.getRequestedBy())) {
            throw new ResourceNotFoundException("Requester not found with ID: " + request.getRequestedBy());
        }
        
        // Validate employee exists
        if (!userRepository.existsById(request.getEmployeeId())) {
            throw new ResourceNotFoundException("Employee not found with ID: " + request.getEmployeeId());
        }
        
        // Validate resource exists
        if (!resourceRepository.existsById(request.getResourceId())) {
            throw new ResourceNotFoundException("Resource not found with ID: " + request.getResourceId());
        }
    }
    
    private void handleResourceAllocation(Request request, RequestStatus oldStatus, RequestStatus newStatus) {
        // If changing to APPROVED from non-APPROVED status, allocate resource
        if (newStatus == RequestStatus.APPROVED && oldStatus != RequestStatus.APPROVED) {
            resourceService.updateResourceAllocation(request.getResourceId(), 1);
        }
        // If changing from APPROVED to non-APPROVED status, deallocate resource
        else if (oldStatus == RequestStatus.APPROVED && newStatus != RequestStatus.APPROVED) {
            resourceService.updateResourceAllocation(request.getResourceId(), -1);
        }
    }
    
    private RequestResponse mapToRequestResponse(Request request) {
        // Fetch related entities for response
        User requester = userRepository.findById(request.getRequestedBy()).orElse(null);
        User employee = userRepository.findById(request.getEmployeeId()).orElse(null);
        Resource resource = resourceRepository.findById(request.getResourceId()).orElse(null);
        
        return new RequestResponse(
            request.getRequestId(),
            request.getRequestedBy(),
            requester != null ? requester.getName() : "Unknown",
            request.getResourceId(),
            resource != null ? resource.getResourceName() : "Unknown",
            request.getEmployeeId(),
            employee != null ? employee.getName() : "Unknown",
            request.getComments(),
            request.getRequestDurationStart(),
            request.getRequestDurationEnd(),
            request.getRequestedAt(),
            request.getStatus(),
            request.getCreatedAt(),
            request.getUpdatedAt()
        );
    }
}