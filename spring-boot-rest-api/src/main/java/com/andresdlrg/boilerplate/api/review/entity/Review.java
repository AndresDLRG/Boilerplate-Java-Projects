package com.andresdlrg.boilerplate.api.review.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import com.andresdlrg.boilerplate.api.book.entity.Book;
import com.andresdlrg.boilerplate.api.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Review entity representing user reviews and ratings for books.
 * 
 * This entity manages user feedback including:
 * - Rating system (1-5 stars)
 * - Review titles and detailed comments
 * - User-book relationship tracking
 * - Review authenticity (one review per user per book)
 * 
 * Features:
 * - Many-to-one relationship with Book
 * - Many-to-one relationship with User
 * - Rating validation (1-5 scale)
 * - Optional title and comment fields
 * - Unique constraint on user-book combination
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * Business Rules:
 * - Each user can only review a book once
 * - Rating must be between 1 and 5
 * - Comments are optional but encouraged
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Integer rating;

    @Column(length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String comment;

    /**
     * Validates that the rating is within the acceptable range (1-5).
     * 
     * @return true if rating is between 1 and 5 inclusive, false otherwise
     */
    public boolean isValidRating() {
        return rating != null && rating >= 1 && rating <= 5;
    }

    /**
     * Checks if the review has a title.
     * 
     * @return true if title is not null and not empty, false otherwise
     */
    public boolean hasTitle() {
        return title != null && !title.trim().isEmpty();
    }

    /**
     * Checks if the review has a comment.
     * 
     * @return true if comment is not null and not empty, false otherwise
     */
    public boolean hasComment() {
        return comment != null && !comment.trim().isEmpty();
    }

    /**
     * Returns the rating as a string of stars.
     * 
     * @return String representation of rating using star symbols
     */
    public String getStarRating() {
        if (rating == null) {
            return "No rating";
        }
        StringBuilder stars = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            if (i <= rating) {
                stars.append("★");
            } else {
                stars.append("☆");
            }
        }
        return stars.toString();
    }

    /**
     * Returns a display title for the review.
     * If no title is provided, returns a default based on rating.
     * 
     * @return Review title or a generated title based on rating
     */
    public String getDisplayTitle() {
        if (hasTitle()) {
            return title;
        }
        
        if (rating == null) {
            return "Review";
        }
        
        switch (rating) {
            case 5: return "Excellent";
            case 4: return "Very Good";
            case 3: return "Good";
            case 2: return "Fair";
            case 1: return "Poor";
            default: return "Review";
        }
    }

    /**
     * Checks if this is a positive review (rating >= 4).
     * 
     * @return true if rating is 4 or 5, false otherwise
     */
    public boolean isPositiveReview() {
        return rating != null && rating >= 4;
    }

    /**
     * Checks if this is a negative review (rating <= 2).
     * 
     * @return true if rating is 1 or 2, false otherwise
     */
    public boolean isNegativeReview() {
        return rating != null && rating <= 2;
    }

    /**
     * Updates the review rating with validation.
     * 
     * @param newRating The new rating to set
     * @throws IllegalArgumentException if rating is not between 1 and 5
     */
    public void updateRating(Integer newRating) {
        if (newRating == null || newRating < 1 || newRating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = newRating;
    }

    /**
     * Returns the reviewer's name.
     * 
     * @return The full name of the user who wrote the review
     */
    public String getReviewerName() {
        return user != null ? user.getFullName() : "Anonymous";
    }
}
