package com.company.oms.user.exception;

/**
 * Thrown when a user is not found or is inactive.
 *
 * This is a domain-specific exception and should be translated
 * into an appropriate HTTP response by the global exception handler.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }
}
