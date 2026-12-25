# URL Shortener

A simple URL Shortener application built using **Java and Spring Boot**. It converts long URLs into shorter, easy-to-share URLs and redirects users to their original destinations.

## Features

- Generate unique short URLs from original URLs.
- Redirect short URLs to their original destinations.
- Store URL mappings in a relational database.
- Generate random alphanumeric short codes.
- Track click counts (planned enhancement).
- Support URL expiration (planned enhancement).

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot
- **Database:** MySQL / PostgreSQL
- **ORM:** Spring Data JPA / Hibernate
- **Build Tool:** Maven
- **API Testing:** Postman

## Architecture

The application follows a layered architecture:

```text
Client
  |
  v
Controller
  |
  v
Service
  |
  v
Repository
  |
  v
MySQL / PostgreSQL
```

### Responsibilities

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic, including short-code generation and URL redirection.
- **Repository:** Handles database operations using Spring Data JPA.
- **Database:** Stores original URLs and their corresponding short codes.

## API Endpoints

### 1. Generate Short URL

Creates a short URL for the provided original URL.

**Endpoint:**
```http
POST /api/urls
```

**Request Body:**
```json
{
  "originalUrl": "https://www.example.com/products/electronics/mobile"
}
```

**Sample Response:**
```json
{
  "shortUrl": "http://localhost:8080/api/x6pMxap"
}
```

### 2. Redirect to Original URL

Redirects the user to the original URL associated with the supplied short code.

**Endpoint:**
```http
GET /api/{shortUrl}
```

**Example:**
```http
GET http://localhost:8080/api/x6pMxap
```

**Expected Response:**
```http
HTTP/1.1 302 Found
Location: https://www.example.com/products/electronics/mobile
```

The browser automatically follows the redirect and opens the original URL.

## Database Design

### Table: `short_urls`

| Column | Description |
|---|---|
| id | Primary key |
| short_url | Generated short code |
| original_url | Original URL |
| created_at | Creation timestamp |
| click_count | Number of redirects |

A unique constraint on `short_url` prevents duplicate short codes.

## Short Code Generation

The application uses Java's `SecureRandom` to generate random alphanumeric short codes.

The character set contains:

- Uppercase letters (A-Z)
- Lowercase letters (a-z)
- Numbers (0-9)

For a 7-character code, the total possible combinations are:

```text
62^7 = 3,521,614,606,208
```

Database-level uniqueness constraints are used as an additional safeguard against collisions.

## Running the Application

### Prerequisites

- Java 21 or later
- Maven
- MySQL or PostgreSQL

### Steps

1. Clone the repository.

```bash
git clone <your-repository-url>
```

2. Navigate to the project directory.

```bash
cd url-shortener
```

3. Configure database credentials in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

4. Start the application.

```bash
./mvnw spring-boot:run
```

5. Access the application at:

```text
http://localhost:8080
```

## Future Enhancements

- User registration and authentication.
- Custom short URL aliases.
- URL expiration support.
- Click tracking and analytics.
- Redis caching for frequently accessed URLs.
- Rate limiting to prevent API abuse.
- Docker support.
- Unit and integration testing.

## Learning Objectives

This project is intended to explore practical backend development and foundational system design concepts:

- REST API development.
- Layered application architecture.
- Database design and indexing.
- Unique identifier generation.
- HTTP status codes and redirection.
- Handling concurrent requests.
- Database constraints and collision handling.
- Caching and scalability considerations.

---

**Project Status:** Work in Progress
