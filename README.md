

This is a high-performance RESTful API for managing financial wallet transactions, built with Java 17 and Spring Boot 3.

 🚀 Features
- **Transaction Processing:** Handles DEPOSIT and WITHDRAW operations.
- **Concurrency Control:** Designed to handle **1000 RPS** per wallet using **Pessimistic Locking** to prevent data inconsistency.
- **Database Migrations:** Managed via **Liquibase**.
- **Containerization:** Fully dockerized with **Docker Compose**.
- **Error Handling:** Global exception handling for 400 (Bad Request/Insufficient Funds) and 404 (Not Found).

## 🛠 Tech Stack
- **Java 17**
- **Spring Boot 3.2.0**
- **PostgreSQL 15**
- **Liquibase**
- **Docker & Docker Compose**
- **Lombok**
- **JUnit 5 / MockMvc**

## 🚦 How to Run

### 1. Build the application
Ensure you have Maven installed, then run:
```bash
./mvnw clean package -DskipTests

Use Docker Compose to start the application and the database:

docker-compose up --build

The application will be available at http://localhost:8080.
📡 API Endpoints
POST /api/v1/wallet
Executes a deposit or withdrawal.
Request Body:
code
JSON
{
  "valletId": "550e8400-e29b-41d4-a716-446655440000",
  "operationType": "DEPOSIT",
  "amount": 1000
}
GET /api/v1/wallets/{WALLET_UUID}
Returns the current balance of the specified wallet.

