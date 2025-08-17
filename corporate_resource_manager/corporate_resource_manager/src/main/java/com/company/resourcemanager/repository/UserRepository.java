package com.company.resourcemanager.repository;

import com.company.resourcemanager.entity.User;
import com.company.resourcemanager.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    
    Optional<User> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<User> findByRole(Role role);
    
    List<User> findByReportingTo(UUID reportingTo);
    
    Page<User> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.name ILIKE %:name%")
    List<User> findByRoleAndNameContaining(@Param("role") Role role, @Param("name") String name);
}
