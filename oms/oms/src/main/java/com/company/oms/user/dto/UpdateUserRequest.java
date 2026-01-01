package com.company.oms.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * UpdateUserRequest represents a full update of a user.
 *
 * Used with PUT APIs where the complete user state
 * must be provided by the client.
 */
public class UpdateUserRequest {

    /**
     * Full name of the user.
     */
    @NotBlank(message = "Name must not be blank")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    /**
     * Phone number of the user.
     */
    @NotBlank(message = "Phone number must not be blank")
    @Size(max = 15, message = "Phone number must not exceed 15 characters")
    private String phone;

    // ======================
    // GETTERS & SETTERS
    // ======================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
