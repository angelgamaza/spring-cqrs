# 🚀 Spring Boot CQRS - Basic Example

A practical Spring Boot example that demonstrates how to build a CQRS-style API using Spring Boot 4.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-%23C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Elasticsearch](https://img.shields.io/badge/Elasticsearch-005571?style=for-the-badge&logo=elasticsearch&logoColor=white)
![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=for-the-badge&logo=flyway&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

This project provides a clear implementation of the Command Query Responsibility Segregation pattern. The application exposes separate command and query APIs for managing riders while keeping the write side and read side intentionally organized.

All the application services are containerized with Docker, running the Spring Boot application on port 8080, PostgreSQL on port 5432 and Elasticsearch on port 9200.

## 📦 Why this Project Exists

- It shows a practical way to structure a Spring Boot application around CQRS principles.
- It separates write operations from query operations to make the system easier to evolve.
- It demonstrates how to combine relational persistence with search-oriented storage in a single example.
- It provides a simple, runnable foundation that can be extended for more complex business domains.

## 🎯 Key Features

- Command-side endpoints for creating, updating and deleting riders.
- Query-side endpoints for retrieving and searching riders.
- PostgreSQL as the write model store.
- Elasticsearch as the read model projection layer.
- Flyway migrations for database initialization.
- Swagger UI for API exploration.
- Dockerized local environment for the application and its dependencies.

## 📂 Project Structure

The codebase is organized into a small set of functional layers that make the CQRS split easy to follow:

- Command layer: write-side controllers, services, DTOs and repositories.
- Query layer: read-side controllers, services, DTOs and search logic.
- Common layer: shared configuration, exceptions and utilities.
- Database migrations: Flyway SQL scripts under the resources folder.

## 🚀 Getting Started

### Prerequisites

To run this application locally, you should have:

- Docker.
- Java 25+.
- Maven 3.8+.

### Build the Application

```bash
mvn clean package
```

### Run the Application

You can start the full stack with Docker Compose:

```bash
docker-compose up --build
```

Alternatively, you can run the application directly with Maven:

```bash
mvn spring-boot:run
```

Once the application is running, you can inspect the API at:

- http://localhost:8080/cqrs/api/swagger-ui/index.html

## 📚 API Reference

The service exposes a compact REST API divided into command and query operations.

### Command Side

Create a rider:

```bash
curl -X POST http://localhost:8080/cqrs/api/v1/riders -H "Content-Type: application/json" -d '{
    "name": "Paco Silva",
    "number": 12,
    "countryId": "00000000-0000-0000-0000-000000000001"
  }'
```

Update a rider:

```bash
curl -X PATCH http://localhost:8080/cqrs/api/v1/riders/00000000-0000-0000-0000-000000000001 -H "Content-Type: application/json" -d '{
    "name": "Paco Silva Updated"
  }'
```

Delete a rider:

```bash
curl -X DELETE http://localhost:8080/cqrs/api/v1/riders/00000000-0000-0000-0000-000000000001
```

### Query Side

Find a rider by ID:

```bash
curl -X GET http://localhost:8080/cqrs/api/v1/riders/00000000-0000-0000-0000-000000000001
```

Search riders with pagination and filters:

```bash
curl -X POST "http://localhost:8080/cqrs/api/v1/riders/search?page=0&size=10"   -H "Content-Type: application/json"   -d '{
    "countryId": "00000000-0000-0000-0000-000000000001"
  }'
```

### Admin Operations

Trigger a full reindex:

```bash
curl -X POST http://localhost:8080/cqrs/api/v1/admin/riders/reindex
```

## 🧩 Notes on the Architecture

The application intentionally keeps the write and read responsibilities separated in code and package structure. The command side handles writes and validations, while the query side focuses on reading and searching data. Elasticsearch is used as the projection layer for the read model, making this example suitable as a starting point for more advanced CQRS implementations.

The implementatio must be modified for production environments in order to use a broker like Kafka instead of internal Event Publisher.

## 👨‍💻 Author

Ángel Gamaza - angel.gamaza@gmail.com
