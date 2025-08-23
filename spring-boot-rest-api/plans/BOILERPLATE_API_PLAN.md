# Boilerplate API Implementation Plan

## 🎯 Project Overview

A comprehensive Spring Boot REST API demonstrating modern Java development practices with CRUD operations for a book management system including authors, genres, reviews, and file management capabilities. This is a pure API project with no UI components except for the interactive Swagger UI documentation.

## 🏗️ Architecture Overview

```text
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Controller    │    │    Service      │    │   Repository    │
│   (REST API)    │────│   (Business)    │────│   (Data Layer)  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│ Request Classes │    │     Mappers     │    │    Entities     │
│Response Records │    │   (MapStruct)   │    │   (JPA/Hibernate)│
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🛠️ Technology Stack

### Core Framework

- **Spring Boot 3.5** (Latest version)
- **Java 21** (Latest LTS with Records support)
- **Maven** (Build tool)

### Data Layer

- **Spring Data JPA** (Data access abstraction)
- **Hibernate 6+** (ORM implementation)
- **PostgreSQL** (Primary database)
- **Redis** (Caching layer)
- **Flyway** (Database migrations)

### API & Documentation

- **OpenAPI 3** (API specification)
- **Swagger UI** (Interactive documentation - only UI component)
- **API Versioning** (URL-based: `/api/v1/`)

### Mapping & Validation

- **MapStruct** (DTO-Entity mapping)
- **Spring Validation** (Bean validation)
- **Request DTOs** (Classes for easier updates and partial updates)
- **Response DTOs** (Records for immutability and simplicity)

### Monitoring & Observability

- **Spring Boot Actuator** (Health checks, metrics)
- **Micrometer** (Metrics collection)
- **OpenTelemetry** (Distributed tracing)
- **Structured Logging** (JSON format with Logback)

### Testing

- **JUnit 5** (Unit testing framework)
- **Testcontainers** (Integration testing)
- **MockMvc** (Web layer testing)
- **WireMock** (External service mocking)

### Infrastructure

- **Docker** (PostgreSQL, Redis containers)
- **Docker Compose** (Local development environment)

## 📊 Domain Model

### Core Entities

1. **User** (for activity tracking)
2. **Author** (with photo support)
3. **Genre**
4. **Publisher**
5. **Book** (with cover image support)
6. **Review** (many-to-many with rating)
7. **UserActivity** (audit trail)

### Relationships

```text
User ──────────────────┐
  │                    │
  │ 1:N                │ 1:N
  ▼                    ▼
Review               UserActivity
  │                    
  │ N:1                
  ▼                    
Book ◄─── N:M ───► Author
  │                    
  │ N:1                
  ▼                    
Genre                  
  │                    
  │ N:1                
  ▼                    
Publisher              
```

## 🚀 Implementation Steps

### Phase 1: Project Setup & Infrastructure

- [x] **Step 1.1**: Initialize Spring Boot project with Maven
- [x] **Step 1.2**: Configure `pom.xml` with all dependencies
- [x] **Step 1.3**: Setup Docker Compose for PostgreSQL and Redis
- [x] **Step 1.4**: Configure application properties (dev, test, prod profiles)
- [x] **Step 1.5**: Setup Flyway for database migrations
- [x] **Step 1.6**: Configure logging with structured JSON format

### Phase 2: Core Infrastructure & Common Components

- [x] **Step 2.1**: Create base entity classes with audit fields
- [x] **Step 2.2**: Reorganize project structure to feature-based packages
- [x] **Step 2.3**: Separate configuration classes by feature (Database, Cache, Web, etc.)
- [x] **Step 2.4**: Move entities to their respective domain packages
- [x] **Step 2.5**: Create base request DTO classes and response DTO records with common validation annotations
- [ ] **Step 2.6**: Create global exception handler and custom exceptions
- [ ] **Step 2.7**: Setup base controller with common functionality
- [ ] **Step 2.8**: Configure MapStruct base mappers
- [ ] **Step 2.9**: Setup testing configuration and test containers
- [ ] **Step 2.10**: Configure file storage service infrastructure (abstracted)
- [ ] **Step 2.11**: Setup caching configuration (Redis)
- [ ] **Step 2.12**: Implement domain events infrastructure (base classes and event publishing)
- [ ] **Step 2.13**: Configure async event processing and event listeners

### Phase 3: User Entity Implementation

- [x] **Step 3.1**: Implement User entity (for activity tracking)
- [ ] **Step 3.2**: Move User entity to user domain package
- [ ] **Step 3.3**: Create User repository interface with custom methods
- [ ] **Step 3.4**: Create User DTOs (CreateUserRequest, UpdateUserRequest, UserResponse, UserSummaryResponse)
- [ ] **Step 3.5**: Create User MapStruct mapper
- [ ] **Step 3.6**: Implement UserService with business logic and caching
- [ ] **Step 3.7**: Implement UserController with full CRUD operations (`/api/v1/users`)
- [ ] **Step 3.8**: Write comprehensive tests for User (repository, service, controller)
- [ ] **Step 3.9**: Add User search and filtering capabilities
- [ ] **Step 3.10**: Add User validation and error handling
- [ ] **Step 3.11**: Implement User domain events (UserCreated, UserUpdated, etc.)

### Phase 4: Genre Entity Implementation

- [x] **Step 4.1**: Implement Genre entity with soft delete
- [ ] **Step 4.2**: Move Genre entity to genre domain package
- [ ] **Step 4.3**: Create Genre repository interface with custom methods
- [ ] **Step 4.4**: Create Genre DTOs (CreateGenreRequest, UpdateGenreRequest, GenreResponse, GenreSummaryResponse)
- [ ] **Step 4.5**: Create Genre MapStruct mapper
- [ ] **Step 4.6**: Implement GenreService with business logic and caching
- [ ] **Step 4.7**: Implement GenreController with full CRUD operations (`/api/v1/genres`)
- [ ] **Step 4.8**: Write comprehensive tests for Genre (repository, service, controller)
- [ ] **Step 4.9**: Add Genre search and filtering capabilities
- [ ] **Step 4.10**: Add Genre validation and error handling
- [ ] **Step 4.11**: Implement Genre domain events (GenreCreated, GenreUpdated, etc.)

### Phase 5: Publisher Entity Implementation

- [x] **Step 5.1**: Implement Publisher entity with soft delete
- [ ] **Step 5.2**: Move Publisher entity to publisher domain package
- [ ] **Step 5.3**: Create Publisher repository interface with custom methods
- [ ] **Step 5.4**: Create Publisher DTOs (CreatePublisherRequest, UpdatePublisherRequest, PublisherResponse, PublisherSummaryResponse)
- [ ] **Step 5.5**: Create Publisher MapStruct mapper
- [ ] **Step 5.6**: Implement PublisherService with business logic and caching
- [ ] **Step 5.7**: Implement PublisherController with full CRUD operations (`/api/v1/publishers`)
- [ ] **Step 5.8**: Write comprehensive tests for Publisher (repository, service, controller)
- [ ] **Step 5.9**: Add Publisher search and filtering capabilities
- [ ] **Step 5.10**: Add Publisher validation and error handling
- [ ] **Step 5.11**: Implement Publisher domain events (PublisherCreated, PublisherUpdated, etc.)

### Phase 6: Author Entity Implementation

- [x] **Step 6.1**: Implement Author entity with soft delete and photo support
- [ ] **Step 6.2**: Move Author entity to author domain package
- [ ] **Step 6.3**: Create Author repository interface with custom methods
- [ ] **Step 6.4**: Create Author DTOs (CreateAuthorRequest, UpdateAuthorRequest, AuthorResponse, AuthorSummaryResponse)
- [ ] **Step 6.5**: Create Author MapStruct mapper
- [ ] **Step 6.6**: Implement AuthorService with business logic, file upload, and caching
- [ ] **Step 6.7**: Implement AuthorController with CRUD operations and photo upload (`/api/v1/authors`)
- [ ] **Step 6.8**: Write comprehensive tests for Author (repository, service, controller)
- [ ] **Step 6.9**: Add Author search and filtering capabilities (name, biography)
- [ ] **Step 6.10**: Add Author validation, error handling, and photo validation
- [ ] **Step 6.11**: Implement Author domain events (AuthorCreated, AuthorPhotoUpdated, etc.)

### Phase 7: Book Entity Implementation

- [x] **Step 7.1**: Implement Book entity with relationships and cover image support
- [ ] **Step 7.2**: Move Book entity to book domain package
- [ ] **Step 7.3**: Create Book repository interface with complex relationship queries
- [ ] **Step 7.4**: Create Book DTOs (CreateBookRequest, UpdateBookRequest, BookResponse, BookSummaryResponse, BookSearchResponse)
- [ ] **Step 7.5**: Create Book MapStruct mapper with relationship handling
- [ ] **Step 7.6**: Implement BookService with complex business logic, file upload, and caching
- [ ] **Step 7.7**: Implement BookController with CRUD, search, filtering, and cover upload (`/api/v1/books`)
- [ ] **Step 7.8**: Write comprehensive tests for Book (repository, service, controller)
- [ ] **Step 7.9**: Add advanced Book search (title, description, genre, author, publication date)
- [ ] **Step 7.10**: Add Book validation, error handling, and cover image validation
- [ ] **Step 7.11**: Implement Book domain events (BookCreated, BookCoverUpdated, BookPublished, etc.)

### Phase 8: Review Entity Implementation

- [x] **Step 8.1**: Implement Review entity with rating
- [ ] **Step 8.2**: Move Review entity to review domain package
- [ ] **Step 8.3**: Create Review repository interface with rating aggregation methods
- [ ] **Step 8.4**: Create Review DTOs (CreateReviewRequest, UpdateReviewRequest, ReviewResponse, ReviewSummaryResponse)
- [ ] **Step 8.5**: Create Review MapStruct mapper
- [ ] **Step 8.6**: Implement ReviewService with rating calculations and caching
- [ ] **Step 8.7**: Implement ReviewController with CRUD and rating aggregation (`/api/v1/reviews`)
- [ ] **Step 8.8**: Write comprehensive tests for Review (repository, service, controller)
- [ ] **Step 8.9**: Add Review search and filtering capabilities
- [ ] **Step 8.10**: Add Review validation and business rule enforcement
- [ ] **Step 8.11**: Implement Review domain events (ReviewSubmitted, ReviewUpdated, etc.)

### Phase 9: UserActivity Entity Implementation

- [x] **Step 9.1**: Implement UserActivity entity for audit trail
- [ ] **Step 9.2**: Create UserActivity repository interface with audit methods
- [ ] **Step 9.3**: Create UserActivity DTOs (UserActivityResponse, UserActivitySummaryResponse)
- [ ] **Step 9.4**: Create UserActivity MapStruct mapper
- [ ] **Step 9.5**: Implement UserActivityService for audit logging
- [ ] **Step 9.6**: Implement UserActivityController for audit trail viewing (`/api/v1/activities`)
- [ ] **Step 9.7**: Write comprehensive tests for UserActivity (repository, service, controller)
- [ ] **Step 9.8**: Add automatic activity logging across all entities
- [ ] **Step 9.9**: Add activity filtering and reporting capabilities
- [ ] **Step 9.10**: Connect UserActivity with domain events (automatic activity logging via event listeners)

### Phase 10: Advanced Features & Integration

- [ ] **Step 10.1**: Implement advanced search across multiple entities
- [ ] **Step 10.2**: Add comprehensive pagination, sorting, and filtering to all endpoints
- [ ] **Step 10.3**: Implement cross-entity validation rules
- [ ] **Step 10.4**: Add file cleanup for soft-deleted entities
- [ ] **Step 10.5**: Implement bulk operations for efficiency
- [ ] **Step 10.6**: Add data export/import capabilities
- [ ] **Step 10.7**: Implement advanced caching strategies with cache invalidation
- [ ] **Step 10.8**: Add performance optimization for complex queries

### Phase 11: API Documentation & OpenAPI

- [ ] **Step 11.1**: Configure OpenAPI 3 specification
- [ ] **Step 11.2**: Add Swagger UI configuration
- [ ] **Step 11.3**: Document all endpoints with examples and schemas
- [ ] **Step 11.4**: Add API versioning documentation
- [ ] **Step 11.5**: Create comprehensive API usage examples for each entity
- [ ] **Step 11.6**: Add request/response examples for all DTOs

### Phase 12: Monitoring & Observability

- [ ] **Step 12.1**: Configure Spring Boot Actuator endpoints
- [ ] **Step 12.2**: Setup Micrometer for Prometheus metrics
- [ ] **Step 12.3**: Configure OpenTelemetry for distributed tracing
- [ ] **Step 12.4**: Add custom metrics for business operations
- [ ] **Step 12.5**: Configure health check indicators
- [ ] **Step 12.6**: Setup structured logging with correlation IDs
- [ ] **Step 12.7**: Add performance monitoring for each entity

### Phase 13: Performance Optimization & Final Polish

- [ ] **Step 13.1**: Optimize database queries with proper indexing
- [ ] **Step 13.2**: Implement lazy loading for relationships
- [ ] **Step 13.3**: Add database connection pooling configuration
- [ ] **Step 13.4**: Optimize file upload/download performance
- [ ] **Step 13.5**: Add response compression
- [ ] **Step 13.6**: Implement efficient pagination for large datasets
- [ ] **Step 13.7**: Performance testing and optimization
- [ ] **Step 13.8**: Security audit and hardening

### Phase 14: Documentation & Deployment

- [ ] **Step 14.1**: Create comprehensive README.md
- [ ] **Step 14.2**: Document API usage examples for each entity
- [ ] **Step 14.3**: Create development setup guide
- [ ] **Step 14.4**: Add Docker deployment configuration
- [ ] **Step 14.5**: Create environment-specific configurations
- [ ] **Step 14.6**: Add monitoring and alerting documentation

## 📁 Project Structure

```text
src/
├── main/
│   ├── java/com/andresdlrg/boilerplate/api/
│   │   ├── config/              # Configuration classes
│   │   ├── common/              # Shared components
│   │   │   ├── dto/            # Base DTOs and common responses
│   │   │   ├── entity/         # Base entities and audit fields
│   │   │   ├── exception/      # Global exception handling
│   │   │   ├── mapper/         # Base MapStruct configuration
│   │   │   ├── service/        # Shared services (FileStorage, etc.)
│   │   │   └── util/           # Utility classes
│   │   ├── user/               # User domain feature
│   │   │   ├── dto/           # User-specific DTOs
│   │   │   ├── entity/        # User entity
│   │   │   ├── repository/    # User repository
│   │   │   ├── service/       # User service
│   │   │   ├── controller/    # User controller
│   │   │   └── mapper/        # User mapper
│   │   ├── genre/              # Genre domain feature
│   │   ├── publisher/          # Publisher domain feature
│   │   ├── author/             # Author domain feature
│   │   ├── book/               # Book domain feature (main aggregate)
│   │   ├── review/             # Review domain feature
│   │   └── activity/           # UserActivity domain feature
│   └── resources/
│       ├── db/migration/       # Flyway migrations
│       ├── static/            # Static files
│       └── application.yml    # Configuration
└── test/
    ├── java/                  # Test classes (mirror main structure)
    └── resources/            # Test resources
```

## 🔧 Key Configuration Files

### Maven Dependencies (Major ones)

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-validation`
- `spring-boot-starter-actuator`
- `spring-boot-starter-cache`
- `spring-boot-starter-data-redis`
- `postgresql`
- `mapstruct`
- `springdoc-openapi-starter-webmvc-ui`
- `micrometer-registry-prometheus`
- `opentelemetry-api`
- `testcontainers-postgresql`

### API Endpoints Overview

```text
/api/v1/
├── users/                     # User management
├── authors/                   # Author CRUD + photo upload
├── genres/                    # Genre CRUD
├── publishers/                # Publisher CRUD
├── books/                     # Book CRUD + cover upload + search
├── reviews/                   # Review CRUD + ratings
└── files/                     # File serving endpoints

/actuator/                     # Health checks and metrics
├── health
├── metrics
├── prometheus
└── info

/swagger-ui/                   # API Documentation (Only UI component)
```

## 📊 Success Metrics

- [ ] All CRUD operations working with proper validation
- [ ] File upload/download functionality operational
- [ ] Search and filtering performing well
- [ ] Caching reducing database load
- [ ] Comprehensive test coverage (>80%)
- [ ] API documentation complete and interactive via Swagger UI
- [ ] Monitoring and observability fully configured
- [ ] Soft delete functionality working correctly
- [ ] Database migrations executing successfully

## 🎯 Next Steps After Completion

This boilerplate will serve as a foundation for:

1. **Authentication Service** - JWT, OAuth2, role-based access
2. **API Gateway** - Rate limiting, request routing
3. **Microservices Architecture** - Breaking into smaller services
4. **Event-Driven Architecture** - Message queues, event sourcing
5. **Cloud Deployment** - Kubernetes, cloud-native features
6. **Frontend Applications** - React, Angular, or Vue.js consuming this API
