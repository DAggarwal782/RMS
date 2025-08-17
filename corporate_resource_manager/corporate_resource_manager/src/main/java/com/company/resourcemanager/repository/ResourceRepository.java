package com.company.resourcemanager.repository;

import com.company.resourcemanager.entity.Resource;
import com.company.resourcemanager.enums.ResourceType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {
    
    List<Resource> findByResourceType(ResourceType resourceType);
    
    List<Resource> findByResourceNameContainingIgnoreCase(String resourceName);
    
    Page<Resource> findByResourceType(ResourceType resourceType, Pageable pageable);
    
    @Query("SELECT r FROM Resource r WHERE r.totalCount > r.allocatedCount")
    List<Resource> findAvailableResources();
    
    @Query("SELECT r FROM Resource r WHERE r.resourceType = :type AND r.totalCount > r.allocatedCount")
    List<Resource> findAvailableResourcesByType(@Param("type") ResourceType type);
    
    @Query("SELECT r FROM Resource r WHERE r.resourceName ILIKE %:name% AND r.totalCount > r.allocatedCount")
    List<Resource> findAvailableResourcesByName(@Param("name") String name);
}