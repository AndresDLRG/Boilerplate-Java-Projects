package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import jakarta.validation.groups.Default;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Utility class for validation operations.
 * 
 * This class provides helper methods for programmatic validation,
 * error message formatting, and common validation patterns.
 * 
 * Key Features:
 * - Programmatic validation with custom groups
 * - Validation error message formatting
 * - Common validation patterns and utilities
 * - Integration with Bean Validation framework
 * 
 * Usage:
 * ```java
 * ValidationResult result = ValidationUtils.validate(request, ValidationGroups.Create.class);
 * if (!result.isValid()) {
 *     throw new ValidationException(result.getErrorMessage());
 * }
 * ```
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public final class ValidationUtils {

    private ValidationUtils() {
        // Utility class - no instantiation
    }

    /**
     * Validation result record containing validation status and error messages.
     */
    public record ValidationResult(
        boolean valid,
        Set<String> errors,
        String errorMessage
    ) {
        
        /**
         * Checks if the validation passed.
         * 
         * @return true if valid, false otherwise
         */
        public boolean isValid() {
            return valid;
        }

        /**
         * Checks if there are validation errors.
         * 
         * @return true if there are errors, false otherwise
         */
        public boolean hasErrors() {
            return !valid && errors != null && !errors.isEmpty();
        }

        /**
         * Gets the number of validation errors.
         * 
         * @return The number of validation errors
         */
        public int getErrorCount() {
            return errors != null ? errors.size() : 0;
        }

        /**
         * Creates a successful validation result.
         * 
         * @return A successful validation result
         */
        public static ValidationResult success() {
            return new ValidationResult(true, Set.of(), "");
        }

        /**
         * Creates a failed validation result.
         * 
         * @param errors Set of error messages
         * @return A failed validation result
         */
        public static ValidationResult failure(Set<String> errors) {
            String message = errors != null && !errors.isEmpty() 
                ? String.join("; ", errors)
                : "Validation failed";
            return new ValidationResult(false, errors != null ? errors : Set.of(), message);
        }

        /**
         * Creates a failed validation result with a single error.
         * 
         * @param error Single error message
         * @return A failed validation result
         */
        public static ValidationResult failure(String error) {
            return failure(Set.of(error));
        }
    }

    /**
     * Validates an object using default validation groups.
     * 
     * @param object The object to validate
     * @param validator The validator instance
     * @param <T> The type of object being validated
     * @return ValidationResult containing the validation outcome
     */
    public static <T> ValidationResult validate(T object, Validator validator) {
        return validate(object, validator, Default.class);
    }

    /**
     * Validates an object using specific validation groups.
     * 
     * @param object The object to validate
     * @param validator The validator instance
     * @param groups The validation groups to apply
     * @param <T> The type of object being validated
     * @return ValidationResult containing the validation outcome
     */
    public static <T> ValidationResult validate(T object, Validator validator, Class<?>... groups) {
        if (object == null) {
            return ValidationResult.failure("Object to validate cannot be null");
        }

        Set<ConstraintViolation<T>> violations = validator.validate(object, groups);
        
        if (violations.isEmpty()) {
            return ValidationResult.success();
        }

        Set<String> errors = violations.stream()
            .map(violation -> formatViolationMessage(violation))
            .collect(Collectors.toSet());

        return ValidationResult.failure(errors);
    }

    /**
     * Formats a constraint violation into a readable error message.
     * 
     * @param violation The constraint violation
     * @param <T> The type of object that was validated
     * @return Formatted error message
     */
    private static <T> String formatViolationMessage(ConstraintViolation<T> violation) {
        String propertyPath = violation.getPropertyPath().toString();
        String message = violation.getMessage();
        Object invalidValue = violation.getInvalidValue();

        // Format: "field 'propertyName': message (current value: 'value')"
        StringBuilder sb = new StringBuilder();
        
        if (!propertyPath.isEmpty()) {
            sb.append("field '").append(propertyPath).append("': ");
        }
        
        sb.append(message);
        
        if (invalidValue != null) {
            String valueStr = invalidValue.toString();
            if (valueStr.length() > 50) {
                valueStr = valueStr.substring(0, 47) + "...";
            }
            sb.append(" (current value: '").append(valueStr).append("')");
        }

        return sb.toString();
    }

    /**
     * Validates a property value using a specific validator.
     * 
     * @param object The object containing the property
     * @param propertyName The property name to validate
     * @param validator The validator instance
     * @param groups The validation groups to apply
     * @param <T> The type of object being validated
     * @return ValidationResult for the specific property
     */
    public static <T> ValidationResult validateProperty(T object, String propertyName, 
                                                       Validator validator, Class<?>... groups) {
        if (object == null) {
            return ValidationResult.failure("Object to validate cannot be null");
        }

        if (propertyName == null || propertyName.trim().isEmpty()) {
            return ValidationResult.failure("Property name cannot be null or empty");
        }

        Set<ConstraintViolation<T>> violations = validator.validateProperty(object, propertyName, groups);
        
        if (violations.isEmpty()) {
            return ValidationResult.success();
        }

        Set<String> errors = violations.stream()
            .map(violation -> formatViolationMessage(violation))
            .collect(Collectors.toSet());

        return ValidationResult.failure(errors);
    }

    /**
     * Checks if a string represents a valid email address.
     * Basic email validation using a simple pattern.
     * 
     * @param email The email string to validate
     * @return true if the email appears valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailPattern);
    }

    /**
     * Checks if a string represents a valid phone number.
     * Basic phone validation allowing various formats.
     * 
     * @param phone The phone string to validate
     * @return true if the phone appears valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        
        // Remove all non-digit characters and check length
        String digitsOnly = phone.replaceAll("[^0-9]", "");
        return digitsOnly.length() >= 10 && digitsOnly.length() <= 15;
    }

    /**
     * Validates that a string contains only alphanumeric characters and common symbols.
     * Useful for usernames, codes, etc.
     * 
     * @param value The string to validate
     * @return true if the string contains only allowed characters, false otherwise
     */
    public static boolean isAlphanumericWithSymbols(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }
        
        String allowedPattern = "^[A-Za-z0-9._-]+$";
        return value.matches(allowedPattern);
    }

    /**
     * Sanitizes a string by removing potentially harmful characters.
     * Basic sanitization for security.
     * 
     * @param input The input string to sanitize
     * @return Sanitized string
     */
    public static String sanitizeString(String input) {
        if (input == null) {
            return null;
        }
        
        return input.trim()
                   .replaceAll("[<>\"'&]", "") // Remove common XSS characters
                   .replaceAll("\\s+", " ");   // Normalize whitespace
    }
}
