# Digicoretasks API - Digicore Junior Developer Assessment

## Introduction
This is my implementation of the Task Management API. More than just fulfilling the requirements, I’ve used this as an opportunity to demonstrate a solid understanding of Spring Boot architecture, clean code principles, and scalable system design.

## Project Description
The Digicoretasks API is a robust task management system that allows for the creation and management of users and their associated tasks. It features a clean, decoupled architecture with a focus on security and scalability.

## Technology Stack
- **Framework**: Spring Boot 3.4.1
- **Language**: Java 21
- **Database**: H2 (In-memory for easy evaluation)
- **Documentation**: OpenAPI 3 (Swagger UI)
- **Tools**: Lombok, Jakarta Validation, Maven

## How to Build the Project
To build the project and run tests, use the Maven wrapper:
```bash
./mvnw clean install
```

## How to Run the Application
You can run the application directly using the Maven wrapper:
```bash
./mvnw spring-boot:run
```
Once started, the API will be accessible at `http://localhost:8080/api/v1`.

## Project Structure
*   `controller`: Handles HTTP requests and response status codes.
*   `service`: Contains business logic and orchestrates data flow between repositories and mappers.
*   `repository`: Standard Spring Data JpaRepositories for database interaction.
*   `entity`: JPA entities representing the database schema.
*   `dto`: Data Transfer Objects (Requests/Responses) to decouple the API from the database models.
*   `mapper`: Dedicated components for translating between DTOs and Entities.
*   `exception`: Centralized error handling using `@ControllerAdvice`.
*   `enums`: Domain-specific constants like `TaskStatus`.

---

## Testing & API Documentation

### Documentation
You can explore the full API, its schemas, and try out the endpoints here:
👉 **[Swagger UI](http://localhost:8080/api/v1/swagger-ui/index.html)**

### Local HTTP Client
If you are using IntelliJ, there is an `api-requests` folder containing `.http` files. These are configured with global variables to allow you to run a "Create" request and automatically use the generated ID in subsequent "Get" or "Update" requests.

### Unit Tests
I've included unit tests for the `UserService` to demonstrate how the interface-based design and mocked mappers allow for isolated, reliable testing.

---

## Design Decisions Made

### 1. Architectural Pattern: Interface-Based Services
I implemented the Service layer as interfaces (`UserService`, `TaskService`) and their corresponding implementations (`UserServiceImpl`, `@TaskServiceImpl`). 
*   **Why?** This follows the Dependency Inversion Principle. It decouples the controllers from the actual implementation logic, making it significantly easier to swap out the behavior (e.g., if we switched to a different task processing engine) and strictly better for unit testing with Mockito.

### 2. ID Strategy: use of UUID
I used `UUID` IDs instead of the conventional `Long` IDs for the entire project. 
*   **Security**: Sequence-based IDs (1, 2, 3...) expose the total number of records and make the API vulnerable to enumeration attacks. UUIDs provide an opaque identifier that protects the underlying data structure.
*   **Scalability**: UUIDs can be generated safely on the application side without waiting for a database round-trip, which is essential for distributed systems.

### 3. Separation of Concerns: The Mapper Layer
Instead of cluttering the services with mapping logic or using `@Builder` directly in the business flow, I externalized every transformation into a dedicated `mapper` package.
*   **Cleanliness**: My `*ServiceImpl` classes now only contain business logic and orchestration.
*   **Predictability**: By having methods like `toUser()` and `toUserResponse()`, I've created a central place to modify how data is translated between our database entities and the outside world.

### 4. API Versioning: `/api/v1`
I implemented a versioning strategy by prefixing all endpoints with `/api/v1`.
*   **Why?** API versioning is crucial for maintainability. It allows us to introduce breaking changes in the future (e.g., `/api/v2`) without breaking existing clients that depend on the current structure.

### 5. Dual Task Retrieval Endpoints
I have kept two endpoints for fetching tasks:
1.  `GET /users/{id}/tasks` (Nested Resource)
2.  `GET /tasks?userId={id}` (Query Parameter)

**The Trade-off:**
 Tasks are independent resources that can exist and be managed separately from users. The query parameter approach provides more flexibility for filtering (like adding status filters), keeps the API consistent with other task crud operations, and allows for future scalability like searching all tasks or filtering by multiple criteria

---