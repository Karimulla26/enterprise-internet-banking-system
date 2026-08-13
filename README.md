# Enterprise Internet Banking System

An enterprise-grade, secure internet banking platform built with Spring Boot, Spring Security, Hibernate JPA, MySQL, Redis, and Docker.

## 🚀 Features

- **Secure JWT Authentication & Authorization**: Token-based authentication with Role-Based Access Control (`ROLE_USER`, `ROLE_ADMIN`).
- **Account Management**: Create and manage Savings and Checking accounts with automatic unique account number generation.
- **Transactional Fund Transfers**: High-concurrency safe money transfers utilizing pessimistic locking (`@Lock(LockModeType.PESSIMISTIC_WRITE)`) and balance checks.
- **Transaction History**: Real-time record keeping for transfer history, cached using **Redis** (`@Cacheable`) for high performance.
- **Swagger UI / OpenAPI Documentation**: Interactive API documentation at `/swagger-ui.html`.
- **Containerized Architecture**: Production-ready `Dockerfile` and `docker-compose.yml` orchestrating Spring Boot, MySQL 8, and Redis.
- **Unit Testing**: Comprehensive unit tests written in JUnit 5 & Mockito.

---

## 🛠️ Technology Stack

- **Core**: Java 17, Spring Boot 3.2.3
- **Security**: Spring Security, JJWT (`io.jsonwebtoken`)
- **Database & Persistence**: Spring Data JPA, Hibernate, MySQL 8, H2 (test)
- **Caching**: Spring Data Redis
- **Documentation**: Springdoc OpenAPI UI (v2.3.0)
- **Containerization**: Docker, Docker Compose
- **Build & Testing**: Maven, JUnit 5, Mockito

---

## 📋 API Endpoints Summary

### Authentication (`/api/v1/auth`)
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/api/v1/auth/register` | Register a new user (`ROLE_USER`, `ROLE_ADMIN`) | No |
| `POST` | `/api/v1/auth/login` | Login and receive JWT Token | No |

### Account Management (`/api/v1/accounts`)
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/api/v1/accounts` | Create a new bank account | Yes (JWT) |
| `GET`  | `/api/v1/accounts/me` | Get all accounts for logged-in user | Yes (JWT) |
| `GET`  | `/api/v1/accounts/{accountNumber}` | Get specific account details | Yes (JWT) |

### Fund Transfers (`/api/v1/transfers`)
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/api/v1/transfers` | Transfer funds between two accounts | Yes (JWT) |

### Transaction History (`/api/v1/transactions`)
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `GET`  | `/api/v1/transactions/history/{accountNumber}` | Get cached transaction history | Yes (JWT) |

---

## 🐳 Quick Start with Docker

```bash
# Clone repository
git clone https://github.com/Karimulla26/enterprise-internet-banking-system.git
cd enterprise-internet-banking-system

# Run with Docker Compose
docker-compose up --build
```

Access Swagger UI at: `http://localhost:8080/swagger-ui.html`

---

## 🧪 Running Unit Tests

```bash
mvn clean test
```

---

## 📄 License
This project is open-source under the [MIT License](LICENSE).
