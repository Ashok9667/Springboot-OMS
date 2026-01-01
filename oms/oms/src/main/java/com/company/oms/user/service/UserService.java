package com.company.oms.user.service;

import com.company.oms.user.dto.CreateUserRequest;
import com.company.oms.user.dto.PatchUserRequest;
import com.company.oms.user.dto.UpdateUserRequest;
import com.company.oms.user.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * UserService defines business operations related to users.
 *
 * Responsibilities:
 * - User lifecycle management
 * - Business validations
 * - Mapping between Entity and DTO
 *
 * Controllers should depend only on this interface.
 */
public interface UserService {

    /**
     * Creates a new user.
     *
     * @param request user creation request
     * @return created user response
     */
    UserResponse createUser(CreateUserRequest request);

    /**
     * Fetches an active user by id.
     *
     * @param userId user identifier
     * @return user response
     */
    UserResponse getUserById(Long userId);

    /**
     * Searches users using optional filters with pagination.
     *
     * @param name optional name filter
     * @param email optional email filter
     * @param active optional active flag
     * @param pageable pagination and sorting
     * @return paged user responses
     */
    Page<UserResponse> searchUsers(
            String name,
            String email,
            Boolean active,
            Pageable pageable);

    /**
     * Fully updates a user (PUT semantics).
     *
     * @param userId user identifier
     * @param request full update request
     */
    void updateUser(Long userId, UpdateUserRequest request);

    /**
     * Partially updates a user (PATCH semantics).
     *
     * @param userId user identifier
     * @param request partial update request
     */
    void patchUser(Long userId, PatchUserRequest request);

    /**
     * Soft deletes (deactivates) a user.
     *
     * @param userId user identifier
     */
    void deleteUser(Long userId);
}
