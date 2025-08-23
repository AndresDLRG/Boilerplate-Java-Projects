package com.andresdlrg.boilerplate.api.common.dto.response;

import java.time.Instant;
import java.util.UUID;

/**
 * Base response record for all entity responses.
 * 
 * This record provides common fields that all entity responses should include:
 * - Entity ID (UUID)
 * - Creation timestamp
 * - Last update timestamp
 * - Soft delete status
 * 
 * Key Features:
 * - Immutable response structure using Java Records
 * - Consistent audit field representation
 * - Type-safe entity identification
 * - Built-in equality and toString methods
 * 
 * Usage:
 * Domain-specific response records should extend this record and add their specific fields.
 * All entity responses will have consistent audit information available.
 * 
 * @param id The unique identifier of the entity
 * @param createdAt When the entity was created
 * @param updatedAt When the entity was last updated
 * @param deleted Whether the entity has been soft deleted
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public record BaseEntityResponse(
    UUID id,
    Instant createdAt,
    Instant updatedAt,
    boolean deleted
) {
    
    /**
     * Checks if this entity is currently active (not deleted).
     * 
     * @return true if the entity is active, false if soft deleted
     */
    public boolean isActive() {
        return !deleted;
    }

    /**
     * Checks if this entity has been recently updated.
     * Considers an entity recently updated if it was modified within the last hour.
     * 
     * @return true if the entity was updated recently, false otherwise
     */
    public boolean isRecentlyUpdated() {
        if (updatedAt == null) return false;
        return updatedAt.isAfter(Instant.now().minusSeconds(3600)); // 1 hour
    }

    /**
     * Gets the age of this entity in seconds since creation.
     * 
     * @return The number of seconds since the entity was created
     */
    public long getAgeInSeconds() {
        if (createdAt == null) return 0;
        return Instant.now().getEpochSecond() - createdAt.getEpochSecond();
    }

    /**
     * Checks if the entity was created today.
     * 
     * @return true if the entity was created today, false otherwise
     */
    public boolean isCreatedToday() {
        if (createdAt == null) return false;
        Instant startOfDay = Instant.now().truncatedTo(java.time.temporal.ChronoUnit.DAYS);
        return createdAt.isAfter(startOfDay);
    }
}
