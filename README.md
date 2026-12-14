# Library Management System

A Java 17 + Spring Boot REST API project for managing a library's book catalogue, members, issue/return transactions, and overdue fines.

> Academic project starter: understand the code, run it locally, test the endpoints, and customize it before submitting it as your own work.

## Technology stack

- Java 17
- Spring Boot 3.4
- Spring Web (REST APIs)
- Spring Data JPA + Hibernate
- H2 for quick local development; MySQL configuration included
- Spring Security (HTTP Basic for development)
- Bean Validation
- Maven
- Swagger / OpenAPI

## Features

- Book CRUD and search by title/author
- Member registration, listing, and safe deletion
- Issue and return workflow with copy availability updates
- Configurable loan period and per-day overdue fine
- Loan history, active loans, and fine lookup
- Input validation and centralized API error responses
- Transactional issue/return operations
- Swagger API documentation
- Postman collection and MySQL schema script

## Run locally

Requirements: JDK 17+ and Maven 3.8+.

```bash
git clone https://github.com/YOUR-USERNAME/library-management-system.git
cd library-management-system
mvn clean test
mvn spring-boot:run
```

The default H2 database persists under `./data/`. Open:
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 console: http://localhost:8080/h2-console

H2 JDBC URL: `jdbc:h2:file:./data/librarydb;MODE=MySQL`  
Username: `sa`  
Password: (blank)

Development HTTP Basic credentials:
- `admin` / `admin123`
- `librarian` / `lib123`

**Security warning:** These credentials and the in-memory user store are for local demonstration only. Do not deploy this configuration to production. Use environment-based secrets, persistent user storage, proper authorization rules, HTTPS, and CSRF protection appropriate to your client.

## Use MySQL

1. Install MySQL 8+.
2. Execute `src/main/resources/schema-mysql.sql` (or allow the configured connection to create the database).
3. Edit `src/main/resources/application-mysql.properties`; replace `CHANGE_ME` with your local password.
4. Start the application:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

Do not commit real database passwords. For a real deployment, use environment variables or a secrets manager.

## API reference

All `/api/**` endpoints require HTTP Basic authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | List all books |
| GET | `/api/books?q=java` | Search by title or author |
| POST | `/api/books` | Add a book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book if no copies are issued |
| GET | `/api/members` | List members |
| POST | `/api/members` | Register a member |
| DELETE | `/api/members/{id}` | Delete member if no active loans |
| POST | `/api/loans/issue?bookId=1&memberId=1` | Issue a book |
| POST | `/api/loans/{id}/return` | Return a book and calculate fine |
| GET | `/api/loans` | Loan history |
| GET | `/api/loans/active` | Active loans |
| GET | `/api/loans/{id}/fine` | Current/final fine |

### Example request: add a book

```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "9780134685991",
  "category": "Programming",
  "totalCopies": 3
}
```

### Example request: register a member

```json
{
  "name": "Aarav Sharma",
  "email": "aarav@example.com",
  "phone": "9876543210"
}
```

## Business rules

- A book cannot be issued when `availableCopies` is zero.
- Issue reduces available copies by one; return increases it by one.
- A loan is active while `returnDate` is null.
- Default loan period: 14 days (`library.loan-days`).
- Default fine: ₹2 per overdue day (`library.fine-per-day`).
- A book's total copies cannot be reduced below the number currently issued.
- Members/books with active loans cannot be deleted.

## Project structure

```text
src/main/java/com/newton/library/
  config/       Security configuration
  controller/   REST endpoints and exception handler
  model/        Book, Member, Loan entities
  repository/   Spring Data repositories
  service/      Business rules and transactions
src/main/resources/
  application.properties
  application-mysql.properties
  schema-mysql.sql
docs/
  DATABASE_DESIGN.md
  PROJECT_REPORT_OUTLINE.md
postman/
  Library-Management-System.postman_collection.json
```

## Before publishing to GitHub

1. Change the sample credentials and remove any real secrets.
2. Run `mvn clean test` and fix any failures.
3. Run the app and test each endpoint in Swagger/Postman.
4. Add screenshots of actual execution to a `screenshots/` folder.
5. Personalize the README with your own implementation details.
6. Never upload PAN/Aadhaar details, passwords, private keys, or personal data.

## Future enhancements

- Frontend using React or Thymeleaf
- Database-backed users and role-specific permissions
- Pagination, sorting, and advanced filters
- Book reservations and waitlists
- Email due-date reminders
- Audit logs and downloadable reports
- JUnit/Mockito unit and integration test coverage
- Flyway database migrations and Docker Compose
