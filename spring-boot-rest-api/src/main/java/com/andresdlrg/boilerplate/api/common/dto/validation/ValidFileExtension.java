package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom validation annotation for file extensions.
 * 
 * This annotation validates that a filename or file path has one of the allowed extensions.
 * It's useful for file upload validation and ensuring only specific file types are accepted.
 * 
 * Usage:
 * ```java
 * public class FileUploadRequest {
 *     @ValidFileExtension(extensions = {"jpg", "jpeg", "png", "gif"})
 *     private String filename;
 * }
 * ```
 * 
 * Key Features:
 * - Validates file extensions against allowed list
 * - Case insensitive validation
 * - Supports multiple allowed extensions
 * - Provides meaningful error messages
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Documented
@Constraint(validatedBy = FileExtensionValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidFileExtension {
    
    /**
     * Default error message.
     */
    String message() default "Invalid file extension";
    
    /**
     * Validation groups.
     */
    Class<?>[] groups() default {};
    
    /**
     * Payload for validation metadata.
     */
    Class<? extends Payload>[] payload() default {};
    
    /**
     * Allowed file extensions (without the dot).
     * Example: {"jpg", "jpeg", "png", "gif"}
     */
    String[] extensions() default {};
    
    /**
     * Whether to allow null values.
     * Default is true (null values pass validation).
     */
    boolean allowNull() default true;
}
