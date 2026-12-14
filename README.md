
# RESTful Bookstore API

A RESTful backend application developed using Java and Spring Boot for managing books and authors. The application provides CRUD operations, advanced searching, filtering, sorting, pagination, input validation, and interactive API documentation.

## Project Overview

The RESTful Bookstore API simplifies the management of book and author information through RESTful web services. It follows a layered architecture to ensure maintainability, modularity, and separation of concerns.

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web MVC | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | Object Relational Mapping |
| H2 Database | Data Storage |
| Maven | Dependency Management |
| Jakarta Validation | Input Validation |
| Swagger / OpenAPI | API Documentation |
| Postman | API Testing |
| VS Code | Development Environment |

## Features

- Create, retrieve, update, and delete authors.
- Create, retrieve, update, and delete books.
- Search books by title with case-insensitive matching.
- Filter books by author ID.
- Filter books by maximum price.
- Filter books within a specified price range.
- Sort books in ascending or descending order.
- Retrieve books using pagination.
- Validate incoming request data.
- Handle validation errors with custom messages.
- Return appropriate HTTP status codes for common operations.
- Interactive API documentation using Swagger UI.
- Persistent storage using an H2 file-based database.

## System Architecture

The application follows a layered architecture:

```text
Client (Postman / Swagger UI)
             |
             v
      Controller Layer
             |
             v
        Service Layer
             |
             v
      Repository Layer
             |
             v
        H2 Database
```

### Architecture Components

- Controller Layer: Handles HTTP requests and responses.
- Service Layer: Implements business logic.
- Repository Layer: Performs database operations using Spring Data JPA.
- Entity Layer: Defines database entities and relationships.
- Exception Layer: Handles validation exceptions.

## Database Design

### Author Entity

| Field | Data Type |
|-------|-----------|
| id | Long |
| name | String |
| email | String |

### Book Entity

| Field | Data Type |
|-------|-----------|
| id | Long |
| title | String |
| isbn | String |
| price | Double |
| publishedYear | Integer |
| author | Author |

### Entity Relationship

One author can be associated with multiple books.

```text
Author (1) -------- (Many) Book
```

## API Endpoints

### Author Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/authors | Create an author |
| GET | /api/authors | Retrieve all authors |
| GET | /api/authors/{id} | Retrieve an author by ID |
| PUT | /api/authors/{id} | Update an author |
| DELETE | /api/authors/{id} | Delete an author |

### Book Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/books | Create a book |
| GET | /api/books | Retrieve all books |
| GET | /api/books/{id} | Retrieve a book by ID |
| PUT | /api/books/{id} | Update a book |
| DELETE | /api/books/{id} | Delete a book |

### Advanced Book Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/books/search?title=java | Search books by title |
| GET | /api/books/author/1 | Filter books by author |
| GET | /api/books/max-price?price=700 | Filter by maximum price |
| GET | /api/books/price-range?minPrice=400&maxPrice=700 | Filter by price range |
| GET | /api/books/sort?sortBy=price&direction=asc | Sort books |
| GET | /api/books/page?page=0&size=5 | Paginate books |

## Sample API Requests

### Create an Author

POST /api/authors

```json
{
  "name": "Joshua Bloch",
  "email": "joshua@example.com"
}
```

### Create a Book

POST /api/books

```json
{
  "title": "Effective Java",
  "isbn": "9780134685991",
  "price": 650.0,
  "publishedYear": 2018,
  "author": {
    "id": 1
  }
}
```

Replace the author ID with an existing author ID.

## Input Validation

The application validates incoming request data using Jakarta Bean Validation.

Validation includes:

- Book title cannot be empty.
- ISBN cannot be empty.
- Book price must be greater than zero.
- Published year must be at least 1450.
- Author information is required.
- Author name cannot be empty.
- Author email must have a valid format.

### Sample Validation Error

```json
{
  "title": "Book title cannot be empty",
  "price": "Book price must be greater than zero"
}
```

## HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Successful retrieval or update |
| 201 Created | Resource created successfully |
| 204 No Content | Resource deleted successfully |
| 400 Bad Request | Request validation failed |
| 404 Not Found | Requested resource does not exist |

## Project Structure

```text
bookstore-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bookstore/bookstore_api/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       ├── exception/
│   │   │       └── BookstoreApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21
- Git
- Postman (optional)
- VS Code or any Java IDE

### Run the Application

Open a terminal in the project root directory.

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

For Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will start at:

http://localhost:8080

## Swagger API Documentation

Swagger UI provides interactive documentation for exploring and testing API endpoints.

Open:

http://localhost:8080/swagger-ui/index.html

## H2 Database Console

Access the H2 database console at:

http://localhost:8080/h2-console

Connection details:

- JDBC URL: jdbc:h2:file:./data/bookstoredb
- Username: sa
- Password: As configured in application.properties

## API Testing

The API has been manually tested using Postman and Swagger UI.

Testing includes:

- Author and book CRUD operations.
- Searching and filtering.
- Sorting and pagination.
- Invalid request validation.
- Nonexistent resource handling.
- Resource update and deletion.

## Future Enhancements

- Extended exception handling.
- Spring Security integration.
- JWT authentication and authorization.
- MySQL or PostgreSQL integration.
- Automated unit and integration testing.
- Docker containerization.
- Cloud deployment.
- Frontend application integration.

## Learning Outcomes

Through this project, I gained practical experience in:

- Java backend development.
- Spring Boot application development.
- RESTful API design.
- Layered architecture.
- Database management using JPA and Hibernate.
- Entity relationships.
- Input validation and exception handling.
- API testing and documentation.

## Developer

**Jaya Prasad**

B.Tech - Computer Science and Engineering

Java | Spring Boot | REST API Development
