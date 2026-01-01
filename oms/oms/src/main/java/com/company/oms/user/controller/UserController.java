package com.company.oms.user.controller;

import com.company.oms.user.dto.CreateUserRequest;
import com.company.oms.user.dto.PatchUserRequest;
import com.company.oms.user.dto.UpdateUserRequest;
import com.company.oms.user.dto.UserResponse;
import com.company.oms.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * UserController exposes REST APIs for managing users.
 *
 * Responsibilities:
 * - Handle HTTP request/response mapping
 * - Delegate business logic to UserService
 * - Use interceptor-populated request context (headers)
 *
 * IMPORTANT:
 * - No business logic
 * - No header validation
 * - No entity exposure
 */
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // =====================================================
    // CREATE USER
    // =====================================================

    /**
     * Creates a new user.
     *
     * POST /api/v1/users
     */
    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Create user request | requestId={} | email={}",
                requestId, request.getEmail());

        UserResponse response = userService.createUser(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // =====================================================
    // GET USER BY ID
    // =====================================================

    /**
     * Fetches a single active user by userId.
     *
     * GET /api/v1/users/{userId}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long userId,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Get user by id | requestId={} | userId={}",
                requestId, userId);

        UserResponse response = userService.getUserById(userId);

        return ResponseEntity.ok(response);
    }

    // =====================================================
    // SEARCH USERS (FILTER + PAGINATION + SORTING)
    // =====================================================

    /**
     * Searches users using optional filters with pagination and sorting.
     *
     * GET /api/v1/users/search
     */
    @GetMapping("/search")
    public ResponseEntity<Page<UserResponse>> searchUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) Boolean active,
            Pageable pageable,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Search users | requestId={}", requestId);

        Page<UserResponse> response =
                userService.searchUsers(name, email, active, pageable);

        return ResponseEntity.ok(response);
    }

    // =====================================================
    // FULL UPDATE (PUT)
    // =====================================================

    /**
     * Fully updates a user.
     *
     * PUT /api/v1/users/{userId}
     */
    @PutMapping("/{userId}")
    public ResponseEntity<Void> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserRequest request,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Update user | requestId={} | userId={}",
                requestId, userId);

        userService.updateUser(userId, request);

        return ResponseEntity.noContent().build();
    }

    // =====================================================
    // PARTIAL UPDATE (PATCH)
    // =====================================================

    /**
     * Partially updates a user.
     *
     * PATCH /api/v1/users/{userId}
     */
    @PatchMapping("/{userId}")
    public ResponseEntity<Void> patchUser(
            @PathVariable Long userId,
            @RequestBody PatchUserRequest request,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Patch user | requestId={} | userId={}",
                requestId, userId);

        userService.patchUser(userId, request);

        return ResponseEntity.noContent().build();
    }

    // =====================================================
    // DELETE USER (SOFT DELETE)
    // =====================================================

    /**
     * Soft deletes (deactivates) a user.
     *
     * DELETE /api/v1/users/{userId}
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long userId,
            HttpServletRequest httpRequest) {

        String requestId =
                (String) httpRequest.getAttribute("X-Request-Id");

        log.debug("Delete user | requestId={} | userId={}",
                requestId, userId);

        userService.deleteUser(userId);

        return ResponseEntity.noContent().build();
    }
}
