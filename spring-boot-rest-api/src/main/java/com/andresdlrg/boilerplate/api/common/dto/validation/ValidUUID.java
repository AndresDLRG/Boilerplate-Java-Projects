package com.andresdlrg.boilerplate.api.common.dto.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Custom validation annotation for UUID strings.
 * 
 * This annotation validates that a string value is a valid UUID format.
 * It can be applied to fields, methods, and parameters.
 * 
 * Usage:
 * ```java
 * public class MyRequest {
 *     @ValidUUID
 *     private String entityId;
 * }
 * ```
 * 
 * Key Features:
 * - Validates UUID format using regex pattern
 * - Supports null values (use @NotNull for null validation)
 * - Provides meaningful error messages
 * - Integrates with Bean Validation framework
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Documented
@Constraint(validatedBy = UUIDValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidUUID {
    
    /**
     * Default error message.
     */
    String message() default "Invalid UUID format";
    
    /**
     * Validation groups.
     */
    Class<?>[] groups() default {};
    
    /**
     * Payload for validation metadata.
     */
    Class<? extends Payload>[] payload() default {};
    
    /**
     * Whether to allow null values.
     * Default is true (null values pass validation).
     */
    boolean allowNull() default true;
}
