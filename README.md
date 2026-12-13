# Enterprise Task & Project Tracker

A clean, layered Java 17 & Spring Boot 3 REST API for managing tasks, tracking statuses, and enforcing domain-level business rules. Built following enterprise backend architecture standards, clean code principles, and automated testing practices.

## Tech Stack
* **Language:** Java 17 (LTS)
* **Framework:** Spring Boot 3.3.5 (Spring Web, Jakarta Bean Validation)
* **Build Tool:** Maven
* **Testing:** JUnit 5 (Jupiter), IntelliJ HTTP Client

## Architecture & Key Concepts
* **Rich Domain Model (`model`):** Encapsulates state and business invariants directly inside entities (`Task`, `User`, `TaskStatus`), preventing invalid states via fail-fast validation.
* **Service Layer (`service`):** Orchestrates business workflows, in-memory thread-safe lookup operations (`UUID`-based), `Optional` null-safety handling, and Java Stream API filtering/grouping.
* **REST Controller (`controller`):** Exposes RESTful endpoints using Java `record` DTOs for immutable request payloads and Jakarta Validation (`@Valid`, `@NotBlank`, `@NotNull`).
* **Centralized Exception Handling (`exception`):** Uses `@RestControllerAdvice` (`GlobalExceptionHandler`) to translate domain and validation exceptions into standardized JSON error responses (`400 Bad Request`, `404 Not Found`).

## Getting Started

### Prerequisites
* JDK 17 or higher
* Maven 3.8+ (or IDE built-in Maven wrapper)

### Running the Application
1. Clone the repository:
   git clone https://github.com/MarkMuhari/enterprise-task-tracker.git
   cd enterprise-task-tracker

2. Start the Spring Boot server (configured to run on port 8081 via src/main/resources/application.yml):
   mvn spring-boot:run
   (Alternatively, run the TaskTrackerApplication main class directly from IntelliJ IDEA.)

## API Endpoints & Testing

The repository includes an executable `api-requests.http` file in the root directory. If you use IntelliJ IDEA, you can open this file and run any request directly with a single click—including positive CRUD flows as well as negative tests for validation (`400`) and missing resources (`404`).

| HTTP Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/tasks` | Create a new task (requires non-blank `title`) |
| `GET` | `/api/tasks` | Retrieve all tasks (supports optional `?status=TODO\|IN_PROGRESS\|DONE` filter) |
| `GET` | `/api/tasks/{id}` | Retrieve a specific task by its `UUID` |
| `PUT` | `/api/tasks/{id}` | Fully update a task's `title` and `description` |
| `PATCH` | `/api/tasks/{id}/status` | Partially update only the task's `status` |

## Running Unit Tests
Execute the JUnit 5 test suite using Maven:
mvn test