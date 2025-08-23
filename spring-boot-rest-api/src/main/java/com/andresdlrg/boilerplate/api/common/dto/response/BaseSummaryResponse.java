package com.andresdlrg.boilerplate.api.common.dto.response;

import java.util.UUID;

/**
 * Base summary response record for entity listings and references.
 * 
 * This record provides a minimal representation of entities suitable for:
 * - Entity listings and collections
 * - Foreign key references in other entities
 * - Dropdown/select options in UIs
 * - Search result summaries
 * 
 * Key Features:
 * - Minimal payload for performance
 * - Consistent entity identification
 * - Immutable structure using Java Records
 * - Suitable for caching and aggregation
 * 
 * Usage:
 * Domain-specific summary records should extend this record with essential fields only.
 * Keep summary responses lightweight for optimal performance in listings.
 * 
 * @param id The unique identifier of the entity
 * @param name The display name or title of the entity
 * @param deleted Whether the entity has been soft deleted
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public record BaseSummaryResponse(
    UUID id,
    String name,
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
     * Gets a display-friendly representation of this entity.
     * Returns the name if available, otherwise a fallback representation.
     * 
     * @return A display-friendly string representation
     */
    public String getDisplayName() {
        if (name != null && !name.trim().isEmpty()) {
            return name.trim();
        }
        return "Entity-" + (id != null ? id.toString().substring(0, 8) : "unknown");
    }

    /**
     * Checks if this entity has a meaningful name.
     * 
     * @return true if the entity has a non-empty name, false otherwise
     */
    public boolean hasName() {
        return name != null && !name.trim().isEmpty();
    }

    /**
     * Creates a minimal representation suitable for logging.
     * 
     * @return A string representation suitable for logs
     */
    public String toLogString() {
        return String.format("%s(id=%s, name='%s', deleted=%s)", 
                            getClass().getSimpleName(),
                            id != null ? id.toString().substring(0, 8) + "..." : "null",
                            name != null ? name : "null",
                            deleted);
    }
}
