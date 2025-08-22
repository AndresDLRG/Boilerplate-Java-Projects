package com.andresdlrg.boilerplate.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import java.time.Duration;

/**
 * Cache configuration for Redis-based caching.
 * 
 * This configuration class handles:
 * - Redis connection and template configuration
 * - Cache manager setup with TTL policies
 * - Serialization strategies for cached objects
 * - Cache-specific configurations for different domains
 * 
 * Features:
 * - JSON serialization for complex objects
 * - Configurable TTL for different cache types
 * - String-based key serialization
 * - Domain-specific cache configurations
 * - Connection pool management
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Configuration
@EnableCaching
public class CacheConfig {

    /**
     * Redis template configuration for object caching.
     * 
     * @param connectionFactory Redis connection factory
     * @return Configured RedisTemplate
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        
        // String serializer for keys
        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());
        
        // JSON serializer for values
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        
        template.afterPropertiesSet();
        return template;
    }

    /**
     * Cache manager configuration with domain-specific TTL settings.
     * 
     * @param connectionFactory Redis connection factory
     * @return Configured RedisCacheManager
     */
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofHours(1))
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(defaultConfig)
                .withCacheConfiguration("users", 
                    defaultConfig.entryTtl(Duration.ofMinutes(30)))
                .withCacheConfiguration("authors", 
                    defaultConfig.entryTtl(Duration.ofHours(2)))
                .withCacheConfiguration("genres", 
                    defaultConfig.entryTtl(Duration.ofHours(6)))
                .withCacheConfiguration("publishers", 
                    defaultConfig.entryTtl(Duration.ofHours(4)))
                .withCacheConfiguration("books", 
                    defaultConfig.entryTtl(Duration.ofHours(1)))
                .withCacheConfiguration("reviews", 
                    defaultConfig.entryTtl(Duration.ofMinutes(15)))
                .withCacheConfiguration("search", 
                    defaultConfig.entryTtl(Duration.ofMinutes(10)))
                .build();
    }

    /**
     * Cache configuration properties.
     * 
     * @return CacheProperties configuration
     */
    @Bean
    @ConfigurationProperties(prefix = "spring.cache")
    public CacheProperties cacheProperties() {
        return new CacheProperties();
    }

    /**
     * Cache configuration properties class.
     */
    public static class CacheProperties {
        private String type = "redis";
        private Redis redis = new Redis();

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public Redis getRedis() {
            return redis;
        }

        public void setRedis(Redis redis) {
            this.redis = redis;
        }

        public static class Redis {
            private Duration timeToLive = Duration.ofHours(1);
            private boolean cacheNullValues = false;
            private String keyPrefix = "boilerplate:";

            public Duration getTimeToLive() {
                return timeToLive;
            }

            public void setTimeToLive(Duration timeToLive) {
                this.timeToLive = timeToLive;
            }

            public boolean isCacheNullValues() {
                return cacheNullValues;
            }

            public void setCacheNullValues(boolean cacheNullValues) {
                this.cacheNullValues = cacheNullValues;
            }

            public String getKeyPrefix() {
                return keyPrefix;
            }

            public void setKeyPrefix(String keyPrefix) {
                this.keyPrefix = keyPrefix;
            }
        }
    }
}
