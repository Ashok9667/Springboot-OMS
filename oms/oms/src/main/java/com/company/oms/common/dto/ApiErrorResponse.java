package com.company.oms.common.dto;

import java.time.LocalDateTime;

/**
 * Standard error response returned by all REST APIs.
 *
 * This ensures consistency across the application and prevents
 * leaking internal exception details to clients.
 */
public class ApiErrorResponse {

    private boolean success;
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;

    public ApiErrorResponse(String errorCode, String message) {
        this.success = false;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
