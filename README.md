# 💸 WalletCore

**A digital wallet and transaction management system built with Java and Spring Boot.**

WalletCore is a backend system designed to manage digital wallets and financial transactions, with a focus on data consistency, transaction integrity, and reliable financial operations.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA & Hibernate
- MySQL
- Bean Validation
- ModelMapper
- Maven

## ✨ Features

### 👤 User Management

- User registration and profile management.
- Password hashing using BCrypt.
- Account deactivation with business rule validation.

### 💳 Wallet Management

- Wallet creation and balance management.
- Automatic wallet activation after the first successful top-up.
- Wallet status management and validation.

### 💰 Transaction Management

- Wallet top-up and withdrawal.
- Balance validation and insufficient funds handling.
- Transaction lifecycle management.
- Tracking rejected transactions and rejection reasons.
- Separation of business rejections and technical failures.
-  Money transfer between wallets.
- Sender and receiver wallet validation.
- Prevention of transfers to the same wallet.

## ⚙️ Technical Highlights

- Layered architecture and separation of responsibilities.
- RESTful API design.
- Independent transaction recording and financial processing.
- Transaction management using `@Transactional` and `REQUIRES_NEW`.
- JPA dirty checking.
- Optimistic locking using `@Version`.
- Centralized exception handling.
- Request validation and DTO mapping.

## 🔄 Transaction Processing

WalletCore separates transaction recording from financial processing to preserve transaction records even when financial operations fail.

```
Transaction Request
        │
        ▼
Create Pending Transaction
        │
        ▼
Financial Processing
        │
        ├── Success ──────────► COMPLETED
        │
        ├── Business Error ───► REJECTED
        │
        └── Technical Error ──► FAILED
```

Financial operations are executed within transactional boundaries to maintain data consistency and prevent partial balance updates.

## 📁 Project Structure

```
walletcore/
├── wallet-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/walletcore/wallet_service/
│   │   │   │       ├── controller/
│   │   │   │       ├── service/
│   │   │   │       ├── repository/
│   │   │   │       ├── model/
│   │   │   │       ├── dto/
│   │   │   │       ├── mapper/
│   │   │   │       ├── enums/
│   │   │   │       └── exception/
│   │   │   └── resources/
│   │   └── test/
│   └── pom.xml
└── README.md
```
**WalletCore** — A personal backend development project exploring digital wallets and reliable transaction processing.

All financial operations are simulated and do not involve real money.
