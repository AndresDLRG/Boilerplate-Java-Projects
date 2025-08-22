package com.andresdlrg.boilerplate.api.common.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Base entity class providing common audit fields for all domain entities.
 * 
 * Features:
 * - UUID-based primary keys
 * - Automatic audit timestamps (created/updated)
 * - Soft delete support with deletedAt timestamp
 * - User tracking for audit trail (createdBy/updatedBy)
 * 
 * This class follows the common entity pattern for Spring Data JPA
 * and provides a foundation for all domain entities in the system.
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {
    
    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "uuid")
    private UUID id;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "deleted_at")
    private OffsetDateTime deletedAt;

    @Column(name = "created_by", columnDefinition = "uuid")
    private UUID createdBy;

    @Column(name = "updated_by", columnDefinition = "uuid")
    private UUID updatedBy;

    /**
     * Marks the entity as soft deleted by setting the deletedAt timestamp.
     * This method should be used instead of physical deletion to maintain data integrity.
     * Note: The updated_at timestamp will be automatically set by the database trigger.
     */
    public void markAsDeleted() {
        this.deletedAt = OffsetDateTime.now();
    }

    /**
     * Checks if the entity is soft deleted.
     * 
     * @return true if the entity has been soft deleted, false otherwise
     */
    public boolean isDeleted() {
        return deletedAt != null;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public OffsetDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(OffsetDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public UUID getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UUID createdBy) {
        this.createdBy = createdBy;
    }

    public UUID getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(UUID updatedBy) {
        this.updatedBy = updatedBy;
    }
}
