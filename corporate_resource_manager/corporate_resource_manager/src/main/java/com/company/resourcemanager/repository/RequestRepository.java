package com.company.resourcemanager.repository;

import com.company.resourcemanager.entity.Request;
import com.company.resourcemanager.enums.RequestStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface RequestRepository extends JpaRepository<Request, UUID> {
    
    List<Request> findByRequestedBy(UUID requestedBy);
    
    List<Request> findByResourceId(UUID resourceId);
    
    List<Request> findByEmployeeId(UUID employeeId);
    
    List<Request> findByStatus(RequestStatus status);
    
    Page<Request> findByRequestedBy(UUID requestedBy, Pageable pageable);
    
    Page<Request> findByStatus(RequestStatus status, Pageable pageable);
    
    @Query("SELECT r FROM Request r WHERE r.status = :status AND r.requestedAt BETWEEN :startDate AND :endDate")
    List<Request> findByStatusAndDateRange(@Param("status") RequestStatus status, 
                                          @Param("startDate") LocalDateTime startDate, 
                                          @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT r FROM Request r WHERE r.requestedBy = :userId AND r.status IN :statuses")
    List<Request> findByUserAndStatuses(@Param("userId") UUID userId, 
                                       @Param("statuses") List<RequestStatus> statuses);
    
    @Query("SELECT COUNT(r) FROM Request r WHERE r.resourceId = :resourceId AND r.status = 'APPROVED'")
    Long countApprovedRequestsByResource(@Param("resourceId") UUID resourceId);
}
