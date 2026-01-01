package com.company.oms.user.repository;

import com.company.oms.user.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository provides persistence operations for UserEntity.
 *
 * Responsibilities:
 * - Basic CRUD operations
 * - Active-only access for soft delete
 * - Dynamic filtering using JPA Specification
 *
 * IMPORTANT:
 * - No business logic
 * - No logging
 * - No DTO usage
 */
@Repository
public interface UserRepository
        extends JpaRepository<UserEntity, Long>,
        JpaSpecificationExecutor<UserEntity> {

    /**
     * Fetches an active user by id.
     *
     * Used by:
     * - GET user
     * - PUT update
     * - PATCH update
     * - DELETE (soft delete)
     *
     * @param id user identifier
     * @return active user if present
     */
    Optional<UserEntity> findByIdAndActiveTrue(Long id);
}
