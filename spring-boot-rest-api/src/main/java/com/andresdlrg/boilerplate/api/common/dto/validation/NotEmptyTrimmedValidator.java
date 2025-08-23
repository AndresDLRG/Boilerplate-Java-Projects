package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator implementation for the @NotEmptyTrimmed annotation.
 * 
 * This validator checks if a string value is not null, not empty,
 * and not blank after trimming whitespace.
 * 
 * Validation Rules:
 * - null values are invalid
 * - empty strings are invalid
 * - strings containing only whitespace are invalid
 * - strings with actual content (after trimming) are valid
 * 
 * Examples:
 * - null -> invalid
 * - "" -> invalid
 * - "   " -> invalid
 * - "hello" -> valid
 * - "  hello  " -> valid (trimmed to "hello")
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public class NotEmptyTrimmedValidator implements ConstraintValidator<NotEmptyTrimmed, String> {

    /**
     * Initializes the validator with the annotation parameters.
     * 
     * @param constraintAnnotation The NotEmptyTrimmed annotation instance
     */
    @Override
    public void initialize(NotEmptyTrimmed constraintAnnotation) {
        // No initialization needed for this validator
    }

    /**
     * Validates the string value.
     * 
     * @param value The string value to validate
     * @param context The validation context
     * @return true if the value is valid, false otherwise
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // null values are invalid
        if (value == null) {
            return false;
        }

        // Check if the trimmed value is not empty
        return !value.trim().isEmpty();
    }

    /**
     * Checks if a string is not empty after trimming without using the annotation.
     * Utility method for programmatic validation.
     * 
     * @param value The string to validate
     * @return true if the value is not empty after trimming, false otherwise
     */
    public static boolean isNotEmptyTrimmed(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Trims and validates a string, returning the trimmed value if valid.
     * 
     * @param value The string to trim and validate
     * @return The trimmed string if valid
     * @throws IllegalArgumentException if the string is null or empty after trimming
     */
    public static String trimAndValidate(String value) {
        if (!isNotEmptyTrimmed(value)) {
            throw new IllegalArgumentException("Value must not be empty or contain only whitespace");
        }
        return value.trim();
    }
}
