package com.andresdlrg.boilerplate.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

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
 * @author Andres DL
 * @version 1.0.0
 * @since 2025-08-15
 */
@SpringBootApplication
@EnableJpaRepositories
@EnableJpaAuditing
@EnableCaching
@EnableTransactionManagement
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
