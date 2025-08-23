package com.andresdlrg.boilerplate.api.common.dto.response;

import java.time.Instant;

/**
 * Standard error response record for API error handling.
 * 
 * This record provides a consistent structure for all API error responses:
 * - Standardized error information
 * - HTTP status and path context
 * - Timestamp for debugging
 * - Optional trace ID for distributed tracing
 * 
 * Key Features:
 * - Immutable error structure using Java Records
 * - Comprehensive error metadata
 * - Integration with global exception handlers
 * - Support for distributed tracing
 * 
 * Usage:
 * This record should be used by global exception handlers to provide
 * consistent error responses across all API endpoints.
 * 
 * @param timestamp When the error occurred
 * @param status HTTP status code
 * @param error HTTP status text (e.g., "Bad Request")
 * @param message Human-readable error message
 * @param path The request path that caused the error
 * @param traceId Optional trace ID for distributed tracing
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
public record ErrorResponse(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path,
    String traceId
) {
    
    /**
     * Creates an error response with current timestamp.
     * 
     * @param status HTTP status code
     * @param error HTTP status text
     * @param message Error message
     * @param path Request path
     * @return ErrorResponse with current timestamp
     */
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(Instant.now(), status, error, message, path, null);
    }

    /**
     * Creates an error response with current timestamp and trace ID.
     * 
     * @param status HTTP status code
     * @param error HTTP status text
     * @param message Error message
     * @param path Request path
     * @param traceId Trace ID for distributed tracing
     * @return ErrorResponse with current timestamp and trace ID
     */
    public static ErrorResponse of(int status, String error, String message, String path, String traceId) {
        return new ErrorResponse(Instant.now(), status, error, message, path, traceId);
    }

    /**
     * Checks if this error response has a trace ID.
     * 
     * @return true if trace ID is present, false otherwise
     */
    public boolean hasTraceId() {
        return traceId != null && !traceId.trim().isEmpty();
    }

    /**
     * Checks if this is a client error (4xx status codes).
     * 
     * @return true if this is a client error, false otherwise
     */
    public boolean isClientError() {
        return status >= 400 && status < 500;
    }

    /**
     * Checks if this is a server error (5xx status codes).
     * 
     * @return true if this is a server error, false otherwise
     */
    public boolean isServerError() {
        return status >= 500 && status < 600;
    }

    /**
     * Gets a formatted error summary for logging.
     * 
     * @return A formatted error summary
     */
    public String getLogSummary() {
        return String.format("[%d] %s - %s (path: %s%s)",
                            status, error, message, path,
                            hasTraceId() ? ", trace: " + traceId : "");
    }
}
