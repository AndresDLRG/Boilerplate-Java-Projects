package com.andresdlrg.boilerplate.api.common.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Standard pagination request class for API endpoints.
 * 
 * This class provides consistent pagination parameters across all API endpoints:
 * - Page number and size validation
 * - Reasonable default values
 * - Integration with Spring Data pagination
 * - Performance safeguards
 * 
 * Key Features:
 * - Bean validation for page parameters
 * - Configurable maximum page size
 * - Zero-based page indexing
 * - Framework integration support
 * 
 * Usage:
 * Controllers can accept this class as a parameter or embed it in other request DTOs.
 * The validation ensures reasonable pagination bounds for performance.
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public class PaginationRequest {

    /**
     * Default page size when none specified.
     */
    public static final int DEFAULT_PAGE_SIZE = 20;

    /**
     * Maximum allowed page size to prevent performance issues.
     */
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * Page number (0-based).
     */
    @PositiveOrZero(message = "Page number must be zero or positive")
    private int page = 0;

    /**
     * Number of elements per page.
     */
    @Min(value = 1, message = "Page size must be at least 1")
    @Max(value = MAX_PAGE_SIZE, message = "Page size must not exceed " + MAX_PAGE_SIZE)
    private int size = DEFAULT_PAGE_SIZE;

    /**
     * Default constructor.
     */
    public PaginationRequest() {
        // Default constructor
    }

    /**
     * Constructor with page and size.
     * 
     * @param page Page number (0-based)
     * @param size Number of elements per page
     */
    public PaginationRequest(int page, int size) {
        this.page = page;
        this.size = size;
    }

    /**
     * Gets the page number.
     * 
     * @return The page number (0-based)
     */
    public int getPage() {
        return page;
    }

    /**
     * Sets the page number.
     * 
     * @param page The page number (0-based)
     */
    public void setPage(int page) {
        this.page = page;
    }

    /**
     * Gets the page size.
     * 
     * @return The number of elements per page
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the page size.
     * 
     * @param size The number of elements per page
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Gets the offset for database queries.
     * 
     * @return The offset (page * size)
     */
    public int getOffset() {
        return page * size;
    }

    /**
     * Checks if this is the first page.
     * 
     * @return true if this is the first page, false otherwise
     */
    public boolean isFirstPage() {
        return page == 0;
    }

    /**
     * Gets the previous page number.
     * 
     * @return The previous page number, or 0 if this is the first page
     */
    public int getPreviousPage() {
        return Math.max(0, page - 1);
    }

    /**
     * Gets the next page number.
     * 
     * @return The next page number
     */
    public int getNextPage() {
        return page + 1;
    }

    /**
     * Creates a Spring Data Pageable from this request.
     * 
     * @return A Spring Data Pageable instance
     */
    public org.springframework.data.domain.Pageable toPageable() {
        return org.springframework.data.domain.PageRequest.of(page, size);
    }

    /**
     * Creates a Spring Data Pageable with sorting from this request.
     * 
     * @param sort The sort specification
     * @return A Spring Data Pageable instance with sorting
     */
    public org.springframework.data.domain.Pageable toPageable(org.springframework.data.domain.Sort sort) {
        return org.springframework.data.domain.PageRequest.of(page, size, sort);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        PaginationRequest that = (PaginationRequest) obj;
        return page == that.page && size == that.size;
    }

    @Override
    public int hashCode() {
        return 31 * page + size;
    }

    @Override
    public String toString() {
        return "PaginationRequest{" +
               "page=" + page +
               ", size=" + size +
               ", offset=" + getOffset() +
               '}';
    }
}
