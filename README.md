# Personal Finance Tracker

A Spring Boot REST API for managing personal finances with expense tracking and budget management.

## Features
- User management
- Log and categorize expenses
- Set and track monthly budgets
- View spending analytics by category and date range
- Recurring expense support

## Tech Stack
- Spring Boot 4.0
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven

## Getting Started

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven

### Setup
1. Clone the repository
2. Create a MySQL database: `CREATE DATABASE finance_tracker;`
3. Update `application.properties` with your MySQL credentials
4. Run: `mvn spring-boot:run`
5. API runs on `http://localhost:8080`

## API Endpoints

### Users
- `POST /api/users/register` - Register a new user
- `GET /api/users/{userId}` - Get user by ID

### Expenses
- `POST /api/expenses/user/{userId}` - Add expense
- `GET /api/expenses/user/{userId}` - Get all expenses
- `GET /api/expenses/user/{userId}/monthly-total` - Get monthly total
- `GET /api/expenses/user/{userId}/category-total` - Get category total
- `PUT /api/expenses/{expenseId}` - Update expense
- `DELETE /api/expenses/{expenseId}` - Delete expense

### Budgets
- `POST /api/budgets/user/{userId}` - Create budget
- `GET /api/budgets/user/{userId}` - Get user budgets
- `GET /api/budgets/user/{userId}/remaining` - Get remaining budget