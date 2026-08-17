# 📚 Library Management System (JWT Authentication)

A secure, monolith REST API for managing a library's book inventory. Built with **Spring Boot**, **Spring Security**, and **JWT**, backed by **MySQL**.

## 🚀 Features
- **JWT Authentication:** Secure login flow generating JSON Web Tokens.
- **Role-Based Authorization:** Secure endpoints for creating, reading, updating, and deleting books.
- **Book Inventory Management:** Full CRUD REST API for books.
- **Swagger Documentation:** Interactive API exploration via OpenAPI.

## 🛠️ Tech Stack
- **Java 17**
- **Spring Boot 4.1.0**
- **Spring Security**
- **JSON Web Tokens (JJWT)**
- **MySQL / Spring Data JPA**
- **Lombok**
- **Swagger (OpenAPI)**

## 🏃 Quick Start

### 1. Database Configuration
Ensure MySQL is running on port 3306. Update `src/main/resources/application.properties` with your database credentials if necessary.

### 2. Run the Application
```bash
./mvnw spring-boot:run
```

### 3. Explore the API
Once the application is running, open the Swagger UI to view and interact with all available endpoints:
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`

## 🔐 Security Flow
1. **Register / Login:** Send a POST request to `/auth/login` with your credentials.
2. **Receive Token:** The server validates the credentials and returns a JWT.
3. **Access Protected Routes:** Include the token in the `Authorization` header (`Bearer <YOUR_TOKEN>`) for subsequent requests to protected endpoints (like creating or deleting books).
