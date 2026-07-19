# Library Management System REST API

A basic backend project built with Spring Boot for managing books, members, and book borrowing records.

The project demonstrates CRUD operations, DTO-based request/response handling, validation, global exception handling, business rules, MySQL integration, and Swagger API documentation.

## Features

### Book Management

- Add a new book
- Get all books
- Get a book by ID
- Update book details
- Delete a book
- Track total and available copies

### Member Management

- Add a new member
- Get all members
- Get a member by ID
- Update member details
- Delete a member

### Borrow Record Management

- Issue a book to a member
- Get all borrow records
- Get a borrow record by ID
- Return an issued book
- Delete a borrow record

### Business Rules

- A book cannot be issued when no copies are available.
- The same member cannot issue the same book again before returning it.
- An already returned book cannot be returned again.
- Available copies decrease when a book is issued.
- Available copies increase when a book is returned.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Jakarta Bean Validation
- Lombok
- Maven
- Swagger / OpenAPI
- Postman

## Project Structure

```text
src/main/java/net/REST/LMS
│
├── controller
│   ├── BookController
│   ├── MemberController
│   └── BorrowRecordController
│
├── services
│   ├── BookService
│   ├── MemberService
│   └── BorrowRecordService
│
├── repository
│   ├── BookRepo
│   ├── MemberRepo
│   └── BorrowRecordRepo
│
├── entity
│   ├── Book
│   ├── Member
│   └── BorrowRecord
│
├── dto
│   ├── BookRequestDto
│   ├── BookResponseDto
│   ├── MemberRequestDto
│   ├── MemberResponseDto
│   ├── BorrowRecordRequestDto
│   └── BorrowRecordResponseDto
│
├── mapper
│   ├── BookMapper
│   ├── MemberMapper
│   └── BorrowRecordMapper
│
└── exception
    ├── GlobalExceptionHandler
    ├── ErrorResponse
    ├── ValidationErrorResponse
    └── custom exception classes
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE lms;
```

Configure `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lms
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

Do not upload your real database username or password to GitHub.

You can set environment variables:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

## Running the Project

Clone the repository:

```bash
git clone <your-repository-url>
cd LMS
```

Run the project:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## Swagger UI

Open Swagger UI in the browser:

```text
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

### Book APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/books` | Add a new book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book by ID |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

### Member APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/members` | Add a new member |
| GET | `/api/members` | Get all members |
| GET | `/api/members/{id}` | Get a member by ID |
| PUT | `/api/members/{id}` | Update a member |
| DELETE | `/api/members/{id}` | Delete a member |

### Borrow Record APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/borrow-records` | Issue a book |
| GET | `/api/borrow-records` | Get all borrow records |
| GET | `/api/borrow-records/{id}` | Get a borrow record by ID |
| PUT | `/api/borrow-records/{id}/return` | Return a book |
| DELETE | `/api/borrow-records/{id}` | Delete a borrow record |

> Update the endpoint paths in this README if your controller mappings are different.

## Sample Requests

### Add Book

```json
{
  "title": "Java Programming",
  "author": "Herbert Schildt",
  "category": "Programming",
  "totalCopies": 3
}
```

### Add Member

```json
{
  "memberName": "Kapil Sharma",
  "memberEmail": "kapil@example.com",
  "memberPhone": "9876543210"
}
```

### Issue Book

```json
{
  "bookId": 1,
  "memberId": 1,
  "dueDate": "2026-08-02"
}
```

## Validation

The project uses DTO validation annotations such as:

- `@NotNull`
- `@NotBlank`
- `@Positive`
- `@Email`
- `@Pattern`
- `@Future`

Example validation error response:

```json
{
  "status": 400,
  "message": "Validation Failed",
  "errors": {
    "title": "Title must not be blank",
    "totalCopies": "Total copies must be positive"
  },
  "timestamp": "2026-07-19T18:20:00"
}
```

## Exception Handling

A global exception handler returns consistent error responses.

| Status | Meaning |
|---|---|
| `400 Bad Request` | Invalid DTO fields or malformed JSON |
| `404 Not Found` | Book, member, or borrow record not found |
| `409 Conflict` | Book already issued, already returned, or no copies available |
| `500 Internal Server Error` | Unexpected server error |

Example response:

```json
{
  "status": 404,
  "message": "Book with id 10 not found",
  "timestamp": "2026-07-19T18:30:00"
}
```

## Main Concepts Demonstrated

- REST API design
- CRUD operations
- Layered architecture
- DTO pattern
- Manual entity–DTO mapping
- Dependency injection
- JPA relationships
- Request validation
- Global exception handling
- Transaction management
- Business-rule validation
- Swagger documentation

## Future Improvements

These features are intentionally left for a more advanced project:

- Spring Security and JWT authentication
- Role-based authorization
- Pagination and sorting
- Advanced searching and filtering
- Reservation system
- Fine calculation
- Email notifications
- Docker deployment
- Unit and integration testing

## Author

Kapil

## License

This project is created for learning and portfolio purposes.