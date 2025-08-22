package com.andresdlrg.boilerplate.api.genre.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Genre entity representing book categories and classifications.
 * 
 * This entity manages book genres such as:
 * - Fiction, Non-fiction, Science Fiction, Romance, etc.
 * - Provides categorization for books
 * - Supports many-to-many relationships with books
 * 
 * Features:
 * - Unique genre names
 * - Optional descriptions for each genre
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "genres")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Genre extends BaseEntity {
    
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Checks if the genre has a description.
     * 
     * @return true if description is not null and not empty, false otherwise
     */
    public boolean hasDescription() {
        return description != null && !description.trim().isEmpty();
    }

    /**
     * Returns a display name for the genre (capitalizes first letter).
     * 
     * @return The genre name with proper capitalization
     */
    public String getDisplayName() {
        if (name == null || name.isEmpty()) {
            return "";
        }
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}
