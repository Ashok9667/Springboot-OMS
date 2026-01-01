package com.company.oms.common.exception;

import com.company.oms.common.dto.ApiErrorResponse;
import com.company.oms.user.exception.UserNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * GlobalExceptionHandler centralizes exception handling for all REST APIs.
 *
 * Responsibilities:
 * - Convert exceptions to proper HTTP responses
 * - Log errors with full stacktrace
 * - Ensure consistent error response structure
 *
 * IMPORTANT:
 * - Controllers do NOT catch exceptions
 * - Interceptor handles header validation
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // =====================================================
    // USER NOT FOUND (404)
    // =====================================================

    /**
     * Handles scenarios where a user is not found or inactive.
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleUserNotFound(
            UserNotFoundException ex) {

        log.error("User not found", ex);

        ApiErrorResponse response =
                new ApiErrorResponse("USER_NOT_FOUND", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    // =====================================================
    // VALIDATION ERRORS (400)
    // =====================================================

    /**
     * Handles validation failures triggered by @Valid.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        log.error("Validation failed", ex);

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error ->
                        error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ApiErrorResponse response =
                new ApiErrorResponse("VALIDATION_FAILED", errorMessage);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // =====================================================
    // GENERIC / UNEXPECTED ERRORS (500)
    // =====================================================

    /**
     * Fallback handler for all unexpected exceptions.
     *
     * Ensures stacktrace is logged internally but
     * not exposed to API consumers.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(
            Exception ex) {

        log.error("Unexpected error occurred", ex);

        ApiErrorResponse response =
                new ApiErrorResponse(
                        "INTERNAL_SERVER_ERROR",
                        "An unexpected error occurred. Please try again later.");

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
