package com.andresdlrg.boilerplate.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.List;

/**
 * Web configuration for REST API and CORS settings.
 * 
 * This configuration class handles:
 * - CORS (Cross-Origin Resource Sharing) configuration
 * - Web MVC customizations
 * - Static resource handling
 * - Request/response interceptors
 * - Content negotiation strategies
 * 
 * Features:
 * - Configurable CORS policies for different environments
 * - API versioning support through URL patterns
 * - Security headers configuration
 * - Request logging and monitoring interceptors
 * - Static content serving for API documentation
 * 
 * @author Andres De La Rosa
 * @since 1.0.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.cors.allowed-origins:http://localhost:3000,http://localhost:8080}")
    private List<String> allowedOrigins;

    @Value("${app.cors.allowed-methods:GET,POST,PUT,DELETE,PATCH,OPTIONS}")
    private List<String> allowedMethods;

    @Value("${app.cors.allowed-headers:*}")
    private List<String> allowedHeaders;

    @Value("${app.cors.exposed-headers:X-Total-Count,X-Page-Number,X-Page-Size}")
    private List<String> exposedHeaders;

    @Value("${app.cors.allow-credentials:true}")
    private boolean allowCredentials;

    @Value("${app.cors.max-age:3600}")
    private long maxAge;

    /**
     * Configure CORS mappings for the application.
     * 
     * @param registry CORS registry to configure
     */
    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns(allowedOrigins.toArray(new String[0]))
                .allowedMethods(allowedMethods.toArray(new String[0]))
                .allowedHeaders(allowedHeaders.toArray(new String[0]))
                .exposedHeaders(exposedHeaders.toArray(new String[0]))
                .allowCredentials(allowCredentials)
                .maxAge(maxAge);
    }

    /**
     * CORS configuration source for Spring Security integration.
     * 
     * @return CorsConfigurationSource for security configuration
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        configuration.setAllowedOriginPatterns(allowedOrigins);
        configuration.setAllowedMethods(allowedMethods);
        configuration.setAllowedHeaders(allowedHeaders);
        configuration.setExposedHeaders(exposedHeaders);
        configuration.setAllowCredentials(allowCredentials);
        configuration.setMaxAge(maxAge);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration);
        return source;
    }

    /**
     * Configure static resource handlers for API documentation and assets.
     * 
     * @param registry Resource handler registry
     */
    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        // Swagger UI resources
        registry.addResourceHandler("/swagger-ui/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/swagger-ui/")
                .resourceChain(false);

        // API documentation resources
        registry.addResourceHandler("/docs/**")
                .addResourceLocations("classpath:/static/docs/")
                .resourceChain(true);

        // Health check and monitoring assets
        registry.addResourceHandler("/actuator/**")
                .addResourceLocations("classpath:/static/actuator/")
                .resourceChain(true);
    }

    /**
     * Register custom interceptors for request processing.
     * 
     * @param registry Interceptor registry
     */
    @Override
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        // Request logging interceptor for API monitoring
        registry.addInterceptor(new RequestLoggingInterceptor())
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/health", "/api/metrics");

        // Rate limiting interceptor for API protection
        registry.addInterceptor(new RateLimitingInterceptor())
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/health");
    }

    /**
     * Request logging interceptor for monitoring and debugging.
     */
    public static class RequestLoggingInterceptor implements org.springframework.web.servlet.HandlerInterceptor {
        
        private static final org.slf4j.Logger logger = 
            org.slf4j.LoggerFactory.getLogger(RequestLoggingInterceptor.class);

        @Override
        public boolean preHandle(@NonNull jakarta.servlet.http.HttpServletRequest request, 
                               @NonNull jakarta.servlet.http.HttpServletResponse response, 
                               @NonNull Object handler) throws Exception {
            
            long startTime = System.currentTimeMillis();
            request.setAttribute("startTime", startTime);
            
            logger.debug("Request started: {} {} from {}", 
                        request.getMethod(), 
                        request.getRequestURI(), 
                        request.getRemoteAddr());
            
            return true;
        }

        @Override
        public void afterCompletion(@NonNull jakarta.servlet.http.HttpServletRequest request, 
                                  @NonNull jakarta.servlet.http.HttpServletResponse response, 
                                  @NonNull Object handler, @Nullable Exception ex) throws Exception {
            
            long startTime = (Long) request.getAttribute("startTime");
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            logger.info("Request completed: {} {} - Status: {} - Duration: {}ms", 
                       request.getMethod(), 
                       request.getRequestURI(), 
                       response.getStatus(), 
                       duration);
            
            if (ex != null) {
                logger.error("Request failed with exception: ", ex);
            }
        }
    }

    /**
     * Rate limiting interceptor for API protection.
     */
    public static class RateLimitingInterceptor implements org.springframework.web.servlet.HandlerInterceptor {
        
        private static final org.slf4j.Logger logger = 
            org.slf4j.LoggerFactory.getLogger(RateLimitingInterceptor.class);

        @Override
        public boolean preHandle(@NonNull jakarta.servlet.http.HttpServletRequest request, 
                               @NonNull jakarta.servlet.http.HttpServletResponse response, 
                               @NonNull Object handler) throws Exception {
            
            // Basic rate limiting logic placeholder
            // In production, integrate with Redis or dedicated rate limiting service
            String clientIp = request.getRemoteAddr();
            String endpoint = request.getRequestURI();
            
            // Log for monitoring
            logger.debug("Rate limiting check for IP: {} on endpoint: {}", clientIp, endpoint);
            
            // TODO: Implement actual rate limiting logic
            // For now, always allow requests
            return true;
        }
    }
}
