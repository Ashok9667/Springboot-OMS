package com.company.oms.user.service;

import com.company.oms.user.dto.CreateUserRequest;
import com.company.oms.user.dto.PatchUserRequest;
import com.company.oms.user.dto.UpdateUserRequest;
import com.company.oms.user.dto.UserResponse;
import com.company.oms.user.entity.UserEntity;
import com.company.oms.user.exception.UserNotFoundException;
import com.company.oms.user.repository.UserRepository;
import com.company.oms.user.service.UserService;
import com.company.oms.user.specification.UserSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * UserServiceImpl contains business logic related to users.
 *
 * IMPORTANT:
 * - No HTTP concerns
 * - No controller logic
 * - Handles entity <-> DTO mapping
 */
@Service
public class UserServiceImpl implements UserService {

    private static final Logger log =
            LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // =====================================================
    // CREATE
    // =====================================================

    @Override
    @Transactional
    public UserResponse createUser(CreateUserRequest request) {

        log.debug("Creating user | email={}", request.getEmail());

        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setActive(true);

        UserEntity saved = userRepository.save(user);

        return toResponse(saved);
    }

    // =====================================================
    // GET BY ID
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {

        log.debug("Fetching user | userId={}", userId);

        UserEntity user = getActiveUserEntity(userId);
        return toResponse(user);
    }

    // =====================================================
    // SEARCH
    // =====================================================

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> searchUsers(
            String name,
            String email,
            Boolean active,
            Pageable pageable) {

        log.debug("Searching users");

        return userRepository
                .findAll(UserSpecification.filterUsers(name, email, active), pageable)
                .map(this::toResponse);
    }

    // =====================================================
    // FULL UPDATE (PUT)
    // =====================================================

    @Override
    @Transactional
    public void updateUser(Long userId, UpdateUserRequest request) {

        log.debug("Updating user (PUT) | userId={}", userId);

        UserEntity user = getActiveUserEntity(userId);

        user.setName(request.getName());
        user.setPhone(request.getPhone());

        userRepository.save(user);
    }

    // =====================================================
    // PARTIAL UPDATE (PATCH)
    // =====================================================

    @Override
    @Transactional
    public void patchUser(Long userId, PatchUserRequest request) {

        log.debug("Patching user | userId={}", userId);

        UserEntity user = getActiveUserEntity(userId);

        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }

        userRepository.save(user);
    }

    // =====================================================
    // DELETE (SOFT DELETE)
    // =====================================================

    @Override
    @Transactional
    public void deleteUser(Long userId) {

        log.debug("Soft deleting user | userId={}", userId);

        UserEntity user = getActiveUserEntity(userId);
        user.setActive(false);

        userRepository.save(user);
    }

    // =====================================================
    // INTERNAL HELPERS
    // =====================================================

    private UserEntity getActiveUserEntity(Long userId) {
        return userRepository.findByIdAndActiveTrue(userId)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Active user not found with id: " + userId));
    }

    private UserResponse toResponse(UserEntity user) {

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
}
