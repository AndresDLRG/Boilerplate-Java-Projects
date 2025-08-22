package com.andresdlrg.boilerplate.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Spring Boot REST API Boilerplate Application
 * 
 * A comprehensive Spring Boot REST API demonstrating modern Java development practices
 * with CRUD operations for a book management system including authors, genres, reviews,
 * and file management capabilities.
 * 
 * Features:
 * - Spring Boot 3.5 with Java 21
 * - Spring Data JPA with PostgreSQL
 * - Redis Caching
 * - OpenAPI/Swagger Documentation
 * - Structured JSON Logging
 * - OpenTelemetry Tracing
 * - Comprehensive Testing with Testcontainers
 * - File Upload Management
 * - Soft Delete Implementation
 * - Audit Trail with User Activities
 * 
 * Configuration is now separated into feature-specific classes:
 * - DatabaseConfig: JPA, transactions, and auditing configuration
 * - CacheConfig: Redis caching configuration
 * - WebConfig: CORS, interceptors, and web MVC configuration
 * - SecurityConfig: Authentication and authorization (placeholder)
 * - ObservabilityConfig: Metrics, health checks, and monitoring
 * 
 * @author Andres De La Rosa
 * @version 1.0.0
 * @since 2025-08-15
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringBootRestApiBoilerplateApplication {

    /**
     * Main method to start the Spring Boot application
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(SpringBootRestApiBoilerplateApplication.class, args);
    }
}
