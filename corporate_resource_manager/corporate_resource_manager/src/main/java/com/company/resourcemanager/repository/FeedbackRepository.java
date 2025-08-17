package com.company.resourcemanager.repository;

import com.company.resourcemanager.entity.Feedback;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, UUID> {
    
    Optional<Feedback> findByRequestId(UUID requestId);
    
    boolean existsByRequestId(UUID requestId);
    
    Page<Feedback> findByFeedbackAtBetween(LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);
    
    @Query("SELECT f FROM Feedback f JOIN f.request r WHERE r.requestedBy = :userId")
    List<Feedback> findFeedbackByUserId(@Param("userId") UUID userId);
    
    @Query("SELECT f FROM Feedback f JOIN f.request r WHERE r.resourceId = :resourceId")
    List<Feedback> findFeedbackByResourceId(@Param("resourceId") UUID resourceId);
}