package com.andresdlrg.boilerplate.api.author.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

/**
 * Author entity representing book authors and writers.
 * 
 * This entity manages information about book authors including:
 * - Personal details and biography
 * - Birth and death dates for historical tracking
 * - Nationality and personal background
 * - Photo and website management
 * - Many-to-many relationships with books
 * 
 * Features:
 * - Complete biographical information
 * - Photo URL for author images
 * - Website URL for author's online presence
 * - Age calculation for living authors
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Author extends BaseEntity {
    
    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String biography;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "death_date")
    private LocalDate deathDate;

    @Column(length = 100)
    private String nationality;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(name = "website_url", length = 500)
    private String websiteUrl;

    /**
     * Checks if the author is currently alive.
     * 
     * @return true if death date is null, false otherwise
     */
    public boolean isAlive() {
        return deathDate == null;
    }

    /**
     * Calculates the current age of the author if alive, or age at death if deceased.
     * 
     * @return The age in years, or null if birth date is not available
     */
    public Integer getAge() {
        if (birthDate == null) {
            return null;
        }
        LocalDate endDate = deathDate != null ? deathDate : LocalDate.now();
        return Period.between(birthDate, endDate).getYears();
    }

    /**
     * Checks if the author has a biography.
     * 
     * @return true if biography is not null and not empty, false otherwise
     */
    public boolean hasBiography() {
        return biography != null && !biography.trim().isEmpty();
    }

    /**
     * Checks if the author has a photo.
     * 
     * @return true if photo URL is not null and not empty, false otherwise
     */
    public boolean hasPhoto() {
        return photoUrl != null && !photoUrl.trim().isEmpty();
    }

    /**
     * Checks if the author has a website.
     * 
     * @return true if website URL is not null and not empty, false otherwise
     */
    public boolean hasWebsite() {
        return websiteUrl != null && !websiteUrl.trim().isEmpty();
    }

    /**
     * Returns a display name with nationality if available.
     * 
     * @return Author name with nationality in parentheses, or just name if no nationality
     */
    public String getDisplayNameWithNationality() {
        if (nationality != null && !nationality.trim().isEmpty()) {
            return name + " (" + nationality + ")";
        }
        return name;
    }

    /**
     * Returns the life span of the author as a formatted string.
     * 
     * @return Life span in format "YYYY-YYYY" or "YYYY-present" for living authors
     */
    public String getLifeSpan() {
        if (birthDate == null) {
            return "Unknown";
        }
        
        String birthYear = String.valueOf(birthDate.getYear());
        
        if (deathDate == null) {
            return birthYear + "-present";
        } else {
            return birthYear + "-" + deathDate.getYear();
        }
    }
}
