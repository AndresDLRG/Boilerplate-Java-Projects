package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

/**
 * Validator implementation for the @ValidUUID annotation.
 * 
 * This validator checks if a string value matches the UUID format pattern.
 * It supports both null values and valid UUID strings.
 * 
 * UUID Format:
 * - 8-4-4-4-12 hexadecimal digits
 * - Case insensitive
 * - Hyphens required in correct positions
 * 
 * Examples of valid UUIDs:
 * - 550e8400-e29b-41d4-a716-446655440000
 * - 6ba7b810-9dad-11d1-80b4-00c04fd430c8
 * - 6ba7b811-9dad-11d1-80b4-00c04fd430c8
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public class UUIDValidator implements ConstraintValidator<ValidUUID, String> {

    /**
     * UUID regex pattern for validation.
     * Matches the standard UUID format: 8-4-4-4-12 hexadecimal digits.
     */
    private static final Pattern UUID_PATTERN = Pattern.compile(
        "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$"
    );

    private boolean allowNull;

    /**
     * Initializes the validator with the annotation parameters.
     * 
     * @param constraintAnnotation The ValidUUID annotation instance
     */
    @Override
    public void initialize(ValidUUID constraintAnnotation) {
        this.allowNull = constraintAnnotation.allowNull();
    }

    /**
     * Validates the UUID string value.
     * 
     * @param value The string value to validate
     * @param context The validation context
     * @return true if the value is valid, false otherwise
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Handle null values based on allowNull configuration
        if (value == null) {
            return allowNull;
        }

        // Handle empty or blank strings
        if (value.trim().isEmpty()) {
            return false;
        }

        // Validate UUID format using regex pattern
        return UUID_PATTERN.matcher(value.trim()).matches();
    }

    /**
     * Checks if a string is a valid UUID without using the annotation.
     * Utility method for programmatic validation.
     * 
     * @param value The string to validate
     * @return true if the value is a valid UUID, false otherwise
     */
    public static boolean isValidUUID(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        return UUID_PATTERN.matcher(value.trim()).matches();
    }

    /**
     * Parses a string to UUID with validation.
     * 
     * @param value The string to parse
     * @return The parsed UUID
     * @throws IllegalArgumentException if the string is not a valid UUID
     */
    public static java.util.UUID parseUUID(String value) {
        if (!isValidUUID(value)) {
            throw new IllegalArgumentException("Invalid UUID format: " + value);
        }
        return java.util.UUID.fromString(value.trim());
    }
}
