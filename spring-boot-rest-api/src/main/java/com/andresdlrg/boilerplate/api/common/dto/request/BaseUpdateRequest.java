package com.andresdlrg.boilerplate.api.common.dto.request;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

/**
 * Base request DTO class for all entity update operations.
 * 
 * This abstract class provides common fields and validation for update requests:
 * - Entity ID validation (required for updates)
 * - Common validation patterns
 * - Extensible structure for domain-specific updates
 * 
 * Key Features:
 * - UUID-based entity identification
 * - Bean validation integration
 * - Consistent update operation patterns
 * - Type-safe entity ID handling
 * 
 * Usage:
 * Domain-specific update DTOs should extend this class and add their specific fields.
 * The ID field is automatically validated as not null for all update operations.
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public abstract class BaseUpdateRequest {

    /**
     * The unique identifier of the entity to update.
     * This field is required for all update operations to ensure
     * the correct entity is being modified.
     */
    @NotNull(message = "Entity ID is required for update operations")
    private UUID id;

    /**
     * Default constructor for frameworks and serialization.
     */
    protected BaseUpdateRequest() {
        // Protected constructor for inheritance
    }

    /**
     * Constructor with entity ID.
     * 
     * @param id The unique identifier of the entity to update
     */
    protected BaseUpdateRequest(UUID id) {
        this.id = id;
    }

    /**
     * Gets the entity ID.
     * 
     * @return The unique identifier of the entity
     */
    public UUID getId() {
        return id;
    }

    /**
     * Sets the entity ID.
     * 
     * @param id The unique identifier of the entity
     */
    public void setId(UUID id) {
        this.id = id;
    }

    /**
     * Checks if this update request has a valid ID.
     * 
     * @return true if the ID is not null, false otherwise
     */
    public boolean hasValidId() {
        return id != null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        BaseUpdateRequest that = (BaseUpdateRequest) obj;
        return id != null ? id.equals(that.id) : that.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
               "id=" + id +
               '}';
    }
}
