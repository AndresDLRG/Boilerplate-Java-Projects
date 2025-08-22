package com.andresdlrg.boilerplate.api.user.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

/**
 * User entity representing system users for activity tracking and reviews.
 * 
 * This entity is primarily used for:
 * - Activity tracking and audit trail
 * - Review management
 * - User identification in the system
 * 
 * Features:
 * - Unique username and email constraints
 * - Full name support (first and last name)
 * - User status tracking
 * - Last login timestamp
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {
    
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "last_login_at")
    private OffsetDateTime lastLoginAt;

    @Column(length = 50)
    private String status;

    /**
     * Returns the full name of the user (first name + last name).
     * 
     * @return The full name as a concatenated string
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Updates the last login timestamp to the current time.
     */
    public void updateLastLogin() {
        this.lastLoginAt = OffsetDateTime.now();
    }

    /**
     * Checks if the user is active.
     * 
     * @return true if the user status is "ACTIVE", false otherwise
     */
    public boolean isActive() {
        return "ACTIVE".equals(status);
    }
}
