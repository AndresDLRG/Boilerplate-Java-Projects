package com.andresdlrg.boilerplate.api.book.entity;

import com.andresdlrg.boilerplate.api.common.entity.BaseEntity;
import com.andresdlrg.boilerplate.api.author.entity.Author;
import com.andresdlrg.boilerplate.api.genre.entity.Genre;
import com.andresdlrg.boilerplate.api.publisher.entity.Publisher;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Book entity representing the main aggregate in the book management system.
 * 
 * This entity manages comprehensive book information including:
 * - Basic book details (title, description, ISBN)
 * - Publication information and metadata
 * - Relationships with authors, genres, and publishers
 * - Cover image and file management
 * - Inventory and pricing information
 * 
 * Features:
 * - Multiple authors support (many-to-many)
 * - Multiple genres classification (many-to-many)
 * - Publisher relationship (many-to-one)
 * - Cover image URL management
 * - Inventory tracking with available quantity
 * - Pricing with currency support
 * - ISBN and ISBN-13 unique constraints
 * - Soft delete capability (inherited from BaseEntity)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book extends BaseEntity {
    
    @Column(nullable = false, length = 500)
    private String title;

    @Column(length = 500)
    private String subtitle;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 20, unique = true)
    private String isbn;

    @Column(length = 20, unique = true)
    private String isbn13;

    @Column(name = "publication_date")
    private LocalDate publicationDate;

    @Column(name = "page_count")
    private Integer pageCount;

    @Column(length = 10)
    private String language;

    @Column(name = "cover_image_url", length = 500)
    private String coverImageUrl;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(length = 3)
    private String currency;

    @Column(name = "available_quantity")
    private Integer availableQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "book_authors",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    @Builder.Default
    private Set<Author> authors = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "book_genres",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    @Builder.Default
    private Set<Genre> genres = new HashSet<>();

    /**
     * Returns the full title including subtitle if available.
     * 
     * @return Full title with subtitle separated by ": " or just title if no subtitle
     */
    public String getFullTitle() {
        if (subtitle != null && !subtitle.trim().isEmpty()) {
            return title + ": " + subtitle;
        }
        return title;
    }

    /**
     * Checks if the book has a cover image.
     * 
     * @return true if cover image URL is not null and not empty, false otherwise
     */
    public boolean hasCoverImage() {
        return coverImageUrl != null && !coverImageUrl.trim().isEmpty();
    }

    /**
     * Checks if the book is currently available (quantity > 0).
     * 
     * @return true if available quantity is greater than 0, false otherwise
     */
    public boolean isAvailable() {
        return availableQuantity != null && availableQuantity > 0;
    }

    /**
     * Calculates the age of the book since publication.
     * 
     * @return The number of years since publication, or null if publication date is not set
     */
    public Integer getAgeInYears() {
        if (publicationDate == null) {
            return null;
        }
        return Period.between(publicationDate, LocalDate.now()).getYears();
    }

    /**
     * Returns a comma-separated string of author names.
     * 
     * @return String containing all author names separated by commas
     */
    public String getAuthorNames() {
        return authors.stream()
                .map(Author::getName)
                .collect(Collectors.joining(", "));
    }

    /**
     * Returns a comma-separated string of genre names.
     * 
     * @return String containing all genre names separated by commas
     */
    public String getGenreNames() {
        return genres.stream()
                .map(Genre::getName)
                .collect(Collectors.joining(", "));
    }

    /**
     * Adds an author to the book.
     * 
     * @param author The author to add
     */
    public void addAuthor(Author author) {
        if (author != null) {
            authors.add(author);
        }
    }

    /**
     * Removes an author from the book.
     * 
     * @param author The author to remove
     */
    public void removeAuthor(Author author) {
        authors.remove(author);
    }

    /**
     * Adds a genre to the book.
     * 
     * @param genre The genre to add
     */
    public void addGenre(Genre genre) {
        if (genre != null) {
            genres.add(genre);
        }
    }

    /**
     * Removes a genre from the book.
     * 
     * @param genre The genre to remove
     */
    public void removeGenre(Genre genre) {
        genres.remove(genre);
    }

    /**
     * Checks if the book has a specific author.
     * 
     * @param author The author to check for
     * @return true if the author is associated with this book, false otherwise
     */
    public boolean hasAuthor(Author author) {
        return authors.contains(author);
    }

    /**
     * Checks if the book belongs to a specific genre.
     * 
     * @param genre The genre to check for
     * @return true if the book belongs to this genre, false otherwise
     */
    public boolean hasGenre(Genre genre) {
        return genres.contains(genre);
    }

    /**
     * Reduces the available quantity by the specified amount.
     * 
     * @param quantity The quantity to reduce
     * @throws IllegalArgumentException if the quantity is invalid or insufficient
     */
    public void reduceQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (availableQuantity == null || availableQuantity < quantity) {
            throw new IllegalArgumentException("Insufficient quantity available");
        }
        availableQuantity -= quantity;
    }

    /**
     * Increases the available quantity by the specified amount.
     * 
     * @param quantity The quantity to add
     * @throws IllegalArgumentException if the quantity is invalid
     */
    public void increaseQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (availableQuantity == null) {
            availableQuantity = quantity;
        } else {
            availableQuantity += quantity;
        }
    }
}
