package com.company.oms.user.dto;

/**
 * PatchUserRequest represents a partial update of a user.
 *
 * Used with PATCH APIs where only provided fields
 * are updated and others remain unchanged.
 */
public class PatchUserRequest {

    /**
     * Updated name of the user (optional).
     */
    private String name;

    /**
     * Updated phone number of the user (optional).
     */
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
