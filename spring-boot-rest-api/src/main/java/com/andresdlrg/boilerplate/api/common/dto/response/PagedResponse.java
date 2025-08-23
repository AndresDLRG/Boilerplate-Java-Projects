package com.andresdlrg.boilerplate.api.common.dto.response;

import java.util.List;

/**
 * Generic paginated response record for API endpoints.
 * 
 * This record provides a standardized structure for paginated API responses:
 * - Consistent pagination metadata
 * - Type-safe content handling
 * - Performance optimization for large datasets
 * - Standard pagination patterns
 * 
 * Key Features:
 * - Generic content type for flexibility
 * - Immutable structure using Java Records
 * - Comprehensive pagination metadata
 * - Easy integration with Spring Data Page
 * 
 * Usage:
 * Use this record for all paginated API responses to ensure consistency.
 * The content can be any type of entity response or summary.
 * 
 * @param <T> The type of content in the page
 * @param content The list of items in this page
 * @param page Current page number (0-based)
 * @param size Number of items per page
 * @param totalElements Total number of elements across all pages
 * @param totalPages Total number of pages
 * @param first Whether this is the first page
 * @param last Whether this is the last page
 * @param empty Whether this page is empty
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public record PagedResponse<T>(
    List<T> content,
    int page,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last,
    boolean empty
) {
    
    /**
     * Gets the number of elements in the current page.
     * 
     * @return The number of elements in this page
     */
    public int getNumberOfElements() {
        return content != null ? content.size() : 0;
    }

    /**
     * Checks if there are more pages available after this one.
     * 
     * @return true if there are more pages, false otherwise
     */
    public boolean hasNext() {
        return !last;
    }

    /**
     * Checks if there are previous pages before this one.
     * 
     * @return true if there are previous pages, false otherwise
     */
    public boolean hasPrevious() {
        return !first;
    }

    /**
     * Gets the next page number (1-based for API consumers).
     * 
     * @return The next page number, or null if this is the last page
     */
    public Integer getNextPage() {
        return hasNext() ? page + 2 : null; // Convert to 1-based
    }

    /**
     * Gets the previous page number (1-based for API consumers).
     * 
     * @return The previous page number, or null if this is the first page
     */
    public Integer getPreviousPage() {
        return hasPrevious() ? page : null; // Convert to 1-based
    }

    /**
     * Gets the current page number (1-based for API consumers).
     * 
     * @return The current page number in 1-based format
     */
    public int getCurrentPage() {
        return page + 1; // Convert to 1-based
    }

    /**
     * Checks if this page contains any content.
     * 
     * @return true if the page has content, false otherwise
     */
    public boolean hasContent() {
        return content != null && !content.isEmpty();
    }

    /**
     * Gets pagination metadata as a formatted string.
     * 
     * @return A string representation of pagination metadata
     */
    public String getPaginationInfo() {
        return String.format("Page %d of %d (showing %d of %d total elements)",
                            getCurrentPage(), totalPages, getNumberOfElements(), totalElements);
    }

    /**
     * Creates an empty page response.
     * 
     * @param <T> The type of content
     * @return An empty page response
     */
    public static <T> PagedResponse<T> emptyPage() {
        return new PagedResponse<>(
            List.of(), 0, 0, 0L, 0, true, true, true
        );
    }

    /**
     * Creates a single page response from a list of items.
     * 
     * @param <T> The type of content
     * @param content The list of items
     * @return A single page response containing all items
     */
    public static <T> PagedResponse<T> singlePage(List<T> content) {
        int size = content != null ? content.size() : 0;
        return new PagedResponse<>(
            content != null ? content : List.of(),
            0, size, size, size > 0 ? 1 : 0, true, true, size == 0
        );
    }
}
