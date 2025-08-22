package com.andresdlrg.boilerplate.api.activity.entity;

import com.andresdlrg.boilerplate.api.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * UserActivity entity representing audit trail and activity tracking.
 * 
 * This entity provides comprehensive audit logging including:
 * - User action tracking across all entities
 * - Entity type and ID for referencing affected records
 * - Action types (CREATE, UPDATE, DELETE, VIEW, etc.)
 * - Contextual metadata in JSON format
 * - Network information (IP address, user agent)
 * - Immutable audit records for compliance
 * 
 * Features:
 * - Many-to-one relationship with User
 * - Generic entity tracking via UUID references
 * - JSON metadata for flexible context storage
 * - Network information capture
 * - Automatic timestamp creation (database-managed)
 * - Immutable records (no updates or deletes)
 * 
 * Use Cases:
 * - Security audit trails
 * - User behavior analytics
 * - Compliance reporting
 * - Data change tracking
 * - System monitoring
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "user_activities")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserActivity {
    
    @Id
    @Column(updatable = false, nullable = false, columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "entity_type", nullable = false, length = 50)
    private String entityType;

    @Column(name = "entity_id", nullable = false, columnDefinition = "uuid")
    private UUID entityId;

    @Column(nullable = false, length = 20)
    private String action;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "jsonb")
    private String metadata;

    @Column(name = "ip_address", columnDefinition = "inet")
    private String ipAddress;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    /**
     * Enumeration of supported activity actions.
     */
    public enum ActivityAction {
        CREATE, UPDATE, DELETE, VIEW, DOWNLOAD, UPLOAD, LOGIN, LOGOUT, SEARCH
    }

    /**
     * Enumeration of supported entity types.
     */
    public enum EntityType {
        USER, AUTHOR, GENRE, PUBLISHER, BOOK, REVIEW
    }

    /**
     * Checks if the activity has metadata.
     * 
     * @return true if metadata is not null and not empty, false otherwise
     */
    public boolean hasMetadata() {
        return metadata != null && !metadata.trim().isEmpty();
    }

    /**
     * Checks if the activity has a description.
     * 
     * @return true if description is not null and not empty, false otherwise
     */
    public boolean hasDescription() {
        return description != null && !description.trim().isEmpty();
    }

    /**
     * Returns the user's display name who performed the activity.
     * 
     * @return The full name of the user or "System" if user is null
     */
    public String getActorName() {
        return user != null ? user.getFullName() : "System";
    }

    /**
     * Checks if this activity represents a creation action.
     * 
     * @return true if action is CREATE, false otherwise
     */
    public boolean isCreateAction() {
        return ActivityAction.CREATE.name().equals(action);
    }

    /**
     * Checks if this activity represents an update action.
     * 
     * @return true if action is UPDATE, false otherwise
     */
    public boolean isUpdateAction() {
        return ActivityAction.UPDATE.name().equals(action);
    }

    /**
     * Checks if this activity represents a delete action.
     * 
     * @return true if action is DELETE, false otherwise
     */
    public boolean isDeleteAction() {
        return ActivityAction.DELETE.name().equals(action);
    }

    /**
     * Checks if this activity represents a view action.
     * 
     * @return true if action is VIEW, false otherwise
     */
    public boolean isViewAction() {
        return ActivityAction.VIEW.name().equals(action);
    }

    /**
     * Returns a formatted description of the activity.
     * 
     * @return Formatted activity description including actor, action, and entity
     */
    public String getFormattedDescription() {
        String actor = getActorName();
        String actionText = action.toLowerCase();
        
        if (hasDescription()) {
            return String.format("%s %s %s: %s", actor, actionText, entityType.toLowerCase(), description);
        } else {
            return String.format("%s %s %s", actor, actionText, entityType.toLowerCase());
        }
    }

    /**
     * Creates a new UserActivity instance for entity creation.
     * 
     * @param user The user performing the action
     * @param entityType The type of entity being created
     * @param entityId The ID of the created entity
     * @param description Optional description of the creation
     * @return New UserActivity instance
     */
    public static UserActivity createActivity(User user, String entityType, UUID entityId, String description) {
        return UserActivity.builder()
                .user(user)
                .entityType(entityType)
                .entityId(entityId)
                .action(ActivityAction.CREATE.name())
                .description(description)
                .build();
    }

    /**
     * Creates a new UserActivity instance for entity updates.
     * 
     * @param user The user performing the action
     * @param entityType The type of entity being updated
     * @param entityId The ID of the updated entity
     * @param description Optional description of the update
     * @return New UserActivity instance
     */
    public static UserActivity updateActivity(User user, String entityType, UUID entityId, String description) {
        return UserActivity.builder()
                .user(user)
                .entityType(entityType)
                .entityId(entityId)
                .action(ActivityAction.UPDATE.name())
                .description(description)
                .build();
    }

    /**
     * Creates a new UserActivity instance for entity deletion.
     * 
     * @param user The user performing the action
     * @param entityType The type of entity being deleted
     * @param entityId The ID of the deleted entity
     * @param description Optional description of the deletion
     * @return New UserActivity instance
     */
    public static UserActivity deleteActivity(User user, String entityType, UUID entityId, String description) {
        return UserActivity.builder()
                .user(user)
                .entityType(entityType)
                .entityId(entityId)
                .action(ActivityAction.DELETE.name())
                .description(description)
                .build();
    }
}
