# Spring Boot REST API Boilerplate

A comprehensive Spring Boot REST API demonstrating modern Java development practices with CRUD operations for a book management system including authors, genres, reviews, and file management capabilities.

## 🚀 Quick Start

### Prerequisites

- **Java 21** (Latest LTS)
- **Maven 3.9+**
- **Docker & Docker Compose**
- **Git**

### Setup Instructions

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd spring-boot-rest-api
   ```

2. **Start infrastructure services**

   ```bash
   # Start PostgreSQL and Redis
   docker-compose -f docker-compose.dev.yml up -d
   
   # Verify services are running
   docker-compose -f docker-compose.dev.yml ps
   ```

3. **Run the application**

   ```bash
   # Using Maven
   ./mvnw spring-boot:run
   
   # Or using your IDE, run SpringBootRestApiBoilerplateApplication.java
   ```

4. **Access the application**
   - **API Base URL**: <http://localhost:8080/api/v1>
   - **Swagger UI**: <http://localhost:8080/swagger-ui.html>
   - **Health Check**: <http://localhost:8080/actuator/health>
   - **Metrics**: <http://localhost:8080/actuator/metrics>

### Development Tools (Optional)

Start with additional development tools:

```bash
# Include pgAdmin and Redis Insight
docker-compose --profile tools up -d

# Access tools
# pgAdmin: http://localhost:8080 (admin@boilerplate.com / admin)
# Redis Insight: http://localhost:8001
```

## 🏗️ Architecture

This project follows a layered architecture:

```text
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Controller    │    │    Service      │    │   Repository    │
│   (REST API)    │────│   (Business)    │────│   (Data Layer)  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   DTOs/Records  │    │     Mappers     │    │    Entities     │
│  (API Layer)    │    │   (MapStruct)   │    │   (JPA/Hibernate)│
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🛠️ Technology Stack

- **Spring Boot 3.5** - Core framework
- **Java 21** - Programming language with Records support
- **PostgreSQL** - Primary database
- **Redis** - Caching layer
- **MapStruct** - DTO mapping
- **OpenAPI/Swagger** - API documentation
- **Flyway** - Database migrations
- **Testcontainers** - Integration testing
- **OpenTelemetry** - Distributed tracing
- **Micrometer** - Metrics collection

## 📊 Domain Model

### Core Entities

- **User** - For activity tracking and reviews
- **Author** - Book authors with photos
- **Genre** - Book categories
- **Publisher** - Publishing companies
- **Book** - Main entity with cover images
- **Review** - User reviews with ratings
- **UserActivity** - Audit trail

### Key Features

- **Soft Delete** - All entities support soft deletion
- **Audit Trail** - Automatic tracking of created/updated timestamps and users
- **File Management** - Support for author photos and book covers
- **Full-text Search** - Efficient search across books and authors
- **Caching** - Redis-based caching for performance
- **Validation** - Comprehensive input validation

## 🔧 Configuration

### Profiles

- **dev** - Development profile with debug logging
- **test** - Testing profile with H2 database
- **prod** - Production profile with security optimizations

### Environment Variables (Production)

```bash
# Database
DATABASE_URL=jdbc:postgresql://localhost:5432/boilerplate_api
DATABASE_USERNAME=postgres
DATABASE_PASSWORD=your_password

# Redis
REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_PASSWORD=your_redis_password

# Server
SERVER_PORT=8080
MANAGEMENT_PORT=8081

# OpenTelemetry
OTEL_EXPORTER_OTLP_ENDPOINT=http://localhost:4317
```

## 📖 API Documentation

### Available Endpoints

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
/swagger-ui/                   # Interactive API documentation
```

### API Features

- **CRUD Operations** - Create, Read, Update, Delete for all entities
- **Search & Filtering** - Advanced search with pagination
- **File Upload** - Support for images with validation
- **Sorting** - Multiple field sorting support
- **Pagination** - Configurable page sizes
- **Error Handling** - Standardized error responses

## 🧪 Testing

### Running Tests

```bash
# Unit tests
./mvnw test

# Integration tests
./mvnw verify

# All tests with coverage
./mvnw clean verify jacoco:report
```

### Test Coverage

View coverage reports at: `target/site/jacoco/index.html`

## 📊 Monitoring

### Health Checks

- **Application Health**: `/actuator/health`
- **Database Health**: `/actuator/health/db`
- **Redis Health**: `/actuator/health/redis`

### Metrics

- **Prometheus Metrics**: `/actuator/prometheus`
- **Application Metrics**: `/actuator/metrics`

### Logs

- **Console Logs**: Colored output for development
- **JSON Logs**: Structured logging for production
- **File Logs**: `logs/application.log`
- **Error Logs**: `logs/application-error.log`

## 🔒 Security Notes

This boilerplate focuses on API functionality without authentication. For production use, consider adding:

- JWT Authentication
- Role-based Authorization
- Rate Limiting
- API Keys
- CORS Configuration

## 📁 Project Structure

```text
src/
├── main/
│   ├── java/com/andresdlrg/boilerplate/api/
│   │   ├── config/              # Configuration classes
│   │   ├── controller/v1/       # REST controllers
│   │   ├── dto/                 # Request/Response DTOs
│   │   ├── entity/              # JPA entities
│   │   ├── exception/           # Custom exceptions
│   │   ├── mapper/              # MapStruct mappers
│   │   ├── repository/          # JPA repositories
│   │   ├── service/             # Business logic
│   │   └── util/                # Utility classes
│   └── resources/
│       ├── db/migration/        # Flyway migrations
│       └── application*.yml     # Configuration files
└── test/                        # Test classes
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For questions and support, please check the [documentation](plans/BOILERPLATE_API_PLAN.md) or create an issue.

---

## Built with ❤️ using Spring Boot 3.5 and Java 21
