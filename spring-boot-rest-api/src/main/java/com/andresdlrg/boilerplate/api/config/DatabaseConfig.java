package com.andresdlrg.boilerplate.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * Database configuration for JPA, Hibernate, and transaction management.
 * 
 * This configuration class handles:
 * - JPA repository scanning and configuration
 * - JPA auditing for automatic timestamp and user tracking
 * - Transaction management
 * - Entity scanning for proper entity discovery
 * - Hibernate-specific optimizations
 * 
 * Features:
 * - Automatic auditing of created/updated timestamps
 * - Transaction management across all services
 * - Optimized entity scanning within the application package
 * - Support for custom repository implementations
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Configuration
@EnableJpaRepositories(
    basePackages = {
        "com.andresdlrg.boilerplate.api.user.repository",
        "com.andresdlrg.boilerplate.api.author.repository",
        "com.andresdlrg.boilerplate.api.genre.repository",
        "com.andresdlrg.boilerplate.api.publisher.repository",
        "com.andresdlrg.boilerplate.api.book.repository",
        "com.andresdlrg.boilerplate.api.review.repository",
        "com.andresdlrg.boilerplate.api.activity.repository"
    }
)
@EnableJpaAuditing
@EnableTransactionManagement
@EntityScan(basePackages = {
    "com.andresdlrg.boilerplate.api.common.entity",
    "com.andresdlrg.boilerplate.api.user.entity",
    "com.andresdlrg.boilerplate.api.author.entity",
    "com.andresdlrg.boilerplate.api.genre.entity",
    "com.andresdlrg.boilerplate.api.publisher.entity",
    "com.andresdlrg.boilerplate.api.book.entity",
    "com.andresdlrg.boilerplate.api.review.entity",
    "com.andresdlrg.boilerplate.api.activity.entity"
})
public class DatabaseConfig {

    /**
     * Database connection pool configuration properties.
     * 
     * @return DatabasePoolProperties configuration
     */
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.hikari")
    public DatabasePoolProperties databasePoolProperties() {
        return new DatabasePoolProperties();
    }

    /**
     * Database pool configuration properties class.
     */
    public static class DatabasePoolProperties {
        private String poolName = "HikariCP-Pool";
        private int maximumPoolSize = 20;
        private int minimumIdle = 5;
        private long idleTimeout = 600000;
        private long maxLifetime = 1800000;
        private long connectionTimeout = 30000;
        private long leakDetectionThreshold = 60000;

        // Getters and setters
        public String getPoolName() {
            return poolName;
        }

        public void setPoolName(String poolName) {
            this.poolName = poolName;
        }

        public int getMaximumPoolSize() {
            return maximumPoolSize;
        }

        public void setMaximumPoolSize(int maximumPoolSize) {
            this.maximumPoolSize = maximumPoolSize;
        }

        public int getMinimumIdle() {
            return minimumIdle;
        }

        public void setMinimumIdle(int minimumIdle) {
            this.minimumIdle = minimumIdle;
        }

        public long getIdleTimeout() {
            return idleTimeout;
        }

        public void setIdleTimeout(long idleTimeout) {
            this.idleTimeout = idleTimeout;
        }

        public long getMaxLifetime() {
            return maxLifetime;
        }

        public void setMaxLifetime(long maxLifetime) {
            this.maxLifetime = maxLifetime;
        }

        public long getConnectionTimeout() {
            return connectionTimeout;
        }

        public void setConnectionTimeout(long connectionTimeout) {
            this.connectionTimeout = connectionTimeout;
        }

        public long getLeakDetectionThreshold() {
            return leakDetectionThreshold;
        }

        public void setLeakDetectionThreshold(long leakDetectionThreshold) {
            this.leakDetectionThreshold = leakDetectionThreshold;
        }
    }
}
