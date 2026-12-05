# WalletCore

WalletCore is a digital wallet and transaction management system built with Java and Spring Boot.

The project focuses on wallet operations, transaction management, data consistency, and handling financial operations in a simulated environment.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Bean Validation
- ModelMapper
- Maven
- Git & GitHub

## Features

### User Management
- User registration and profile management.
- Password hashing using BCrypt.
- User account deactivation with business validations.

### Wallet Management
- Wallet creation and balance management.
- Automatic wallet activation after the first successful top-up.
- Wallet status validation.

### Transaction Management
- Wallet top-up.
- Transaction status management.
- Tracking rejected transactions and rejection reasons.
- Separation of business and technical failures.
- Independent transaction recording and financial processing.

## Technical Highlights

- Layered architecture and separation of responsibilities.
- RESTful API design.
- Transaction management using `@Transactional` and `REQUIRES_NEW`.
- JPA dirty checking.
- Optimistic locking using `@Version`.
- Centralized exception handling.
- Request validation and DTO mapping.

## Project Structure

    walletcore/
    ├── wallet-service/
    │   ├── src/main/java/
    │   │   ├── controller/
    │   │   ├── service/
    │   │   ├── repository/
    │   │   ├── model/
    │   │   ├── dto/
    │   │   ├── mapper/
    │   │   └── exception/
    │   └── pom.xml
    └── README.md

## Development Roadmap

- [x] Project setup and database design
- [x] User management
- [x] Wallet management
- [x] Wallet top-up
- [ ] Money transfer
- [ ] Transaction history and dynamic filtering
- [ ] Concurrency and rollback testing
- [ ] Notification service integration
- [ ] Unit and integration testing
- [ ] API documentation
- [ ] Docker configuration

## Project Status

Under active development.

This project is intended for learning and demonstrating backend development concepts. Financial operations are simulated and do not involve real money.
