package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Validator implementation for the @ValidFileExtension annotation.
 * 
 * This validator checks if a filename has one of the allowed file extensions.
 * The validation is case insensitive and supports multiple allowed extensions.
 * 
 * Validation Rules:
 * - null values are handled based on allowNull configuration
 * - empty strings are invalid
 * - filenames without extensions are invalid
 * - filenames with disallowed extensions are invalid
 * - filenames with allowed extensions are valid
 * 
 * Examples (for extensions = {"jpg", "png"}):
 * - null -> valid if allowNull=true, invalid if allowNull=false
 * - "" -> invalid
 * - "file" -> invalid (no extension)
 * - "file.txt" -> invalid (txt not allowed)
 * - "file.jpg" -> valid
 * - "file.PNG" -> valid (case insensitive)
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public class FileExtensionValidator implements ConstraintValidator<ValidFileExtension, String> {

    private Set<String> allowedExtensions;
    private boolean allowNull;

    /**
     * Initializes the validator with the annotation parameters.
     * 
     * @param constraintAnnotation The ValidFileExtension annotation instance
     */
    @Override
    public void initialize(ValidFileExtension constraintAnnotation) {
        this.allowNull = constraintAnnotation.allowNull();
        this.allowedExtensions = Arrays.stream(constraintAnnotation.extensions())
                                      .map(String::toLowerCase)
                                      .collect(Collectors.toSet());
    }

    /**
     * Validates the filename value.
     * 
     * @param value The filename to validate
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

        // If no extensions are specified, any file is valid
        if (allowedExtensions.isEmpty()) {
            return true;
        }

        // Extract file extension
        String extension = getFileExtension(value.trim());
        if (extension == null) {
            return false; // No extension found
        }

        // Check if extension is allowed (case insensitive)
        return allowedExtensions.contains(extension.toLowerCase());
    }

    /**
     * Extracts the file extension from a filename.
     * 
     * @param filename The filename to extract extension from
     * @return The file extension (without dot) or null if no extension
     */
    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return null; // No extension or ends with dot
        }
        return filename.substring(lastDotIndex + 1);
    }

    /**
     * Checks if a filename has a valid extension without using the annotation.
     * Utility method for programmatic validation.
     * 
     * @param filename The filename to validate
     * @param allowedExtensions Array of allowed extensions
     * @return true if the filename has a valid extension, false otherwise
     */
    public static boolean hasValidExtension(String filename, String... allowedExtensions) {
        if (filename == null || filename.trim().isEmpty()) {
            return false;
        }

        if (allowedExtensions == null || allowedExtensions.length == 0) {
            return true; // No restrictions
        }

        FileExtensionValidator validator = new FileExtensionValidator();
        String extension = validator.getFileExtension(filename.trim());
        if (extension == null) {
            return false;
        }

        Set<String> allowed = Arrays.stream(allowedExtensions)
                                   .map(String::toLowerCase)
                                   .collect(Collectors.toSet());
        return allowed.contains(extension.toLowerCase());
    }

    /**
     * Gets the file extension from a filename.
     * 
     * @param filename The filename
     * @return The file extension (without dot) or null if no extension
     */
    public static String extractExtension(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return null;
        }
        
        FileExtensionValidator validator = new FileExtensionValidator();
        return validator.getFileExtension(filename.trim());
    }
}
