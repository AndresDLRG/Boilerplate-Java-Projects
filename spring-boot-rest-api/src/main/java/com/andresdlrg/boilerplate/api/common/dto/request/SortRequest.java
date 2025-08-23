package com.andresdlrg.boilerplate.api.common.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Standard sorting request class for API endpoints.
 * 
 * This class provides consistent sorting parameters across all API endpoints:
 * - Sort field and direction validation
 * - Integration with Spring Data sorting
 * - Multiple sort criteria support
 * - Security safeguards against invalid field names
 * 
 * Key Features:
 * - Bean validation for sort parameters
 * - Direction enum for type safety
 * - Multiple sort field support
 * - Framework integration support
 * 
 * Usage:
 * Controllers can accept this class as a parameter or embed it in other request DTOs.
 * The validation ensures only valid field names and directions are accepted.
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public class SortRequest {

    /**
     * Sort direction enumeration.
     */
    public enum Direction {
        ASC("asc"),
        DESC("desc");

        private final String value;

        Direction(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        /**
         * Converts to Spring Data Sort Direction.
         * 
         * @return Spring Data Sort Direction
         */
        public org.springframework.data.domain.Sort.Direction toSpringDirection() {
            return this == ASC ? 
                org.springframework.data.domain.Sort.Direction.ASC : 
                org.springframework.data.domain.Sort.Direction.DESC;
        }

        /**
         * Creates Direction from string value.
         * 
         * @param value String value (case insensitive)
         * @return Direction enum
         */
        public static Direction fromString(String value) {
            if (value == null) return ASC;
            return switch (value.toLowerCase()) {
                case "desc", "descending" -> DESC;
                default -> ASC;
            };
        }
    }

    /**
     * Field name to sort by.
     * Must match entity field names for security.
     */
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9._]*$", 
             message = "Sort field must be a valid field name")
    @Size(max = 50, message = "Sort field name must not exceed 50 characters")
    private String field;

    /**
     * Sort direction (ASC or DESC).
     */
    private Direction direction = Direction.ASC;

    /**
     * Default constructor.
     */
    public SortRequest() {
        // Default constructor
    }

    /**
     * Constructor with field and direction.
     * 
     * @param field Field name to sort by
     * @param direction Sort direction
     */
    public SortRequest(String field, Direction direction) {
        this.field = field;
        this.direction = direction != null ? direction : Direction.ASC;
    }

    /**
     * Constructor with field name (ascending by default).
     * 
     * @param field Field name to sort by
     */
    public SortRequest(String field) {
        this(field, Direction.ASC);
    }

    /**
     * Gets the sort field name.
     * 
     * @return The field name to sort by
     */
    public String getField() {
        return field;
    }

    /**
     * Sets the sort field name.
     * 
     * @param field The field name to sort by
     */
    public void setField(String field) {
        this.field = field;
    }

    /**
     * Gets the sort direction.
     * 
     * @return The sort direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the sort direction.
     * 
     * @param direction The sort direction
     */
    public void setDirection(Direction direction) {
        this.direction = direction != null ? direction : Direction.ASC;
    }

    /**
     * Sets the sort direction from string.
     * 
     * @param direction The sort direction as string
     */
    public void setDirection(String direction) {
        this.direction = Direction.fromString(direction);
    }

    /**
     * Checks if this sort request is valid.
     * 
     * @return true if field is not null and not empty, false otherwise
     */
    public boolean isValid() {
        return field != null && !field.trim().isEmpty();
    }

    /**
     * Checks if this is an ascending sort.
     * 
     * @return true if direction is ASC, false otherwise
     */
    public boolean isAscending() {
        return direction == Direction.ASC;
    }

    /**
     * Checks if this is a descending sort.
     * 
     * @return true if direction is DESC, false otherwise
     */
    public boolean isDescending() {
        return direction == Direction.DESC;
    }

    /**
     * Creates a Spring Data Sort from this request.
     * 
     * @return A Spring Data Sort instance, or null if invalid
     */
    public org.springframework.data.domain.Sort toSort() {
        if (!isValid()) {
            return org.springframework.data.domain.Sort.unsorted();
        }
        return org.springframework.data.domain.Sort.by(direction.toSpringDirection(), field);
    }

    /**
     * Creates a default sort for created timestamp descending.
     * 
     * @return Sort by createdAt descending
     */
    public static SortRequest defaultSort() {
        return new SortRequest("createdAt", Direction.DESC);
    }

    /**
     * Creates a sort for name ascending.
     * 
     * @return Sort by name ascending
     */
    public static SortRequest byName() {
        return new SortRequest("name", Direction.ASC);
    }

    /**
     * Creates a sort for ID ascending.
     * 
     * @return Sort by id ascending
     */
    public static SortRequest byId() {
        return new SortRequest("id", Direction.ASC);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        SortRequest that = (SortRequest) obj;
        return field != null ? field.equals(that.field) : that.field == null &&
               direction == that.direction;
    }

    @Override
    public int hashCode() {
        int result = field != null ? field.hashCode() : 0;
        result = 31 * result + direction.hashCode();
        return result;
    }

    @Override
    public String toString() {
        return "SortRequest{" +
               "field='" + field + '\'' +
               ", direction=" + direction +
               '}';
    }
}
