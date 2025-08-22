package com.andresdlrg.boilerplate.api.publisher.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Year;

/**
 * Publisher entity representing publishing companies and organizations.
 * 
 * This entity manages information about book publishers including:
 * - Company details and history
 * - Contact information and locations
 * - Website and online presence
 * - One-to-many relationships with books
 * 
 * Features:
 * - Unique publisher names
 * - Founded year tracking
 * - Headquarters location
 * - Website URL management
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "publishers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Publisher extends BaseEntity {
    
    @Column(nullable = false, unique = true, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "founded_year")
    private Integer foundedYear;

    @Column(length = 255)
    private String headquarters;

    @Column(name = "website_url", length = 500)
    private String websiteUrl;

    /**
     * Checks if the publisher has a description.
     * 
     * @return true if description is not null and not empty, false otherwise
     */
    public boolean hasDescription() {
        return description != null && !description.trim().isEmpty();
    }

    /**
     * Checks if the publisher has a website URL.
     * 
     * @return true if website URL is not null and not empty, false otherwise
     */
    public boolean hasWebsite() {
        return websiteUrl != null && !websiteUrl.trim().isEmpty();
    }

    /**
     * Calculates the age of the publisher in years.
     * 
     * @return The number of years since founding, or null if founded year is not set
     */
    public Integer getAgeInYears() {
        if (foundedYear == null) {
            return null;
        }
        return Year.now().getValue() - foundedYear;
    }

    /**
     * Checks if the publisher was founded in a given year.
     * 
     * @param year The year to check
     * @return true if the publisher was founded in the specified year, false otherwise
     */
    public boolean wasFoundedIn(int year) {
        return foundedYear != null && foundedYear.equals(year);
    }

    /**
     * Returns a display name with headquarters if available.
     * 
     * @return Publisher name with headquarters in parentheses, or just name if no headquarters
     */
    public String getDisplayNameWithLocation() {
        if (headquarters != null && !headquarters.trim().isEmpty()) {
            return name + " (" + headquarters + ")";
        }
        return name;
    }
}
