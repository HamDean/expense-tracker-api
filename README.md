# Expense Tracker API

A RESTful API for tracking personal expenses, built with **Spring Boot**.  
This application allows users to securely manage their expenses, categorize spending, and monitor financial activity through authenticated endpoints.

## Features

- User registration and authentication with **JWT**
- Secure access to protected endpoints
- Create, read, update, and delete expenses
- Categorize expenses
- Track expense history
- Input validation and exception handling
- API documentation with **Swagger/OpenAPI**
- Environment variable configuration support

---

## Tech Stack

- **Java 25**
- **Spring Boot**
- **Spring Security**
- **JWT Authentication**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Maven**
- **Swagger/OpenAPI (SpringDoc)**

---

## Project Structure

```bash
src/main/java/com/example/expensetracker
├── config/          # Security and app configurations
├── controller/      # REST controllers
├── dto/             # Request and response DTOs
├── entity/          # JPA entities
├── exception/       # Custom exceptions and handlers
├── repository/      # Data access layer
├── security/        # JWT and authentication logic
├── service/        # Business logic
└── ExpenseTrackerApiApplication.java
```

---

## API Base URL

```bash
http://localhost:8080/
```

---

## Authentication

This API uses **JWT Bearer Token Authentication**.

### Register

```http
POST /auth/register
```

Example request:

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

---

### Login

```http
POST /auth/login
```

Example request:

```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

Example response:

```json
{
  "accessToken": "your-jwt-token",
  "refreshToken": "your-refresh-token"
}
```

Use the access token in protected requests:

```http
Authorization: Bearer <your-token>
```

---

## Expense Endpoints

### Get all expenses

```http
GET /expenses
```

---

### Get expense by ID

```http
GET /expenses/{id}
```

---

### Create expense

```http
POST /expenses
```

Example request:

```json
{
  "title": "Groceries",
  "amount": 150.75,
  "category": "Food",
  "description": "Weekly shopping"
}
```

---

### Update expense

```http
PUT /expenses/{id}
```

---

### Delete expense

```http
DELETE /expenses/{id}
```

---

## Running the Project

### Prerequisites

Install:

- Java 25
- MySQL
- Git

---

### 1. Clone the repository

```bash
git clone https://github.com/HamDean/expense-tracker-api.git
cd expense-tracker-api
```

---

### 2. Configure environment variables

Create a `.env` file in the root directory:

```env
DB_URL=jdbc:mysql://localhost:3306/expense_tracker
DB_USERNAME=your_db_username
DB_PASSWORD=your_db_password

JWT_SECRET=your_super_secret_key
```

---

### 3. Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

---

## API Documentation (Swagger)

After running the application, access Swagger UI:

```bash
http://localhost:8080/api-docs.html
```

If Spring Security is enabled, make sure Swagger endpoints are permitted in your security configuration.

---

## Database

Make sure MySQL is running and create the database:

```sql
CREATE DATABASE expense_tracker;
```

Hibernate can auto-generate tables depending on your configuration:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

## Example Security Configuration for Swagger

If Swagger UI is blocked by Spring Security, allow these endpoints:

```java
.requestMatchers(
    "/api-docs",
    "/api-docs/**",
    "/swagger-ui/**"
  ).permitAll()
```

---

## Future Improvements

- Budget planning
- Expense analytics dashboard
- Monthly reports
- Export expenses to CSV/PDF
- Email notifications
- Multi-currency support

---


## Author

**Nurudeen Hamzah**
