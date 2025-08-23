package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom validation annotation for non-empty trimmed strings.
 * 
 * This annotation validates that a string value is not null, not empty,
 * and not blank after trimming whitespace. It's stricter than @NotBlank
 * as it also validates after trimming.
 * 
 * Usage:
 * ```java
 * public class MyRequest {
 *     @NotEmptyTrimmed
 *     private String name;
 * }
 * ```
 * 
 * Key Features:
 * - Validates null, empty, and blank values
 * - Trims whitespace before validation
 * - Provides meaningful error messages
 * - Integrates with Bean Validation framework
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Documented
@Constraint(validatedBy = NotEmptyTrimmedValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface NotEmptyTrimmed {
    
    /**
     * Default error message.
     */
    String message() default "Value must not be empty or contain only whitespace";
    
    /**
     * Validation groups.
     */
    Class<?>[] groups() default {};
    
    /**
     * Payload for validation metadata.
     */
    Class<? extends Payload>[] payload() default {};
}
