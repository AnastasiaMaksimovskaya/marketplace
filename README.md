# Marketplace Project 🛒

[![Java](https://img.shields.io/badge/Java-17-blue)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/SpringBoot-3.2-green)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-18-blue)](https://reactjs.org/)
[![Docker](https://img.shields.io/badge/Docker-20.10-blue)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow)](LICENSE)

**Marketplace** is a pet project that represents an online trading platform. It demonstrates a **microservices
architecture** using **Java (Spring Boot)** and **React**, with containerization using **Docker**.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Architecture](#architecture)
- [Technologies](#technologies)
- [Microservices](#microservices)
- [Installation & Running](#installation--running)
    - [Local Setup](#local-setup)
    - [Docker](#docker)
- [Project Structure](#project-structure)
- [TODO / Future Plans](#todo--future-plans)

---

## Project Overview

Marketplace allows users to:

- Browse products
- Add products to a shopping cart
- Place orders

**Project goals:**

- Practice microservices architecture
- Integrate backend and frontend
- Work with Spring Boot, WebFlux, REST API
- Build a modern React frontend

---

## Architecture

The project follows a **microservices architecture**:

                             ┌─────────────────────┐
                             │ Frontend Modules    │
                             └─────────┬───────────┘
                                       │
                                       ▼
                                ┌─────────────┐
                                │ API Gateway │
                                │ Spring Boot │
                                └──────┬──────┘
                ┌───────────────┬─────────────┬────────────────────┬───────────────────┐
                ▼               ▼             ▼                    ▼                   ▼
         ┌─────────────┐ ┌─────────────┐┌────────────────┐┌────────────────┐ ┌────────────────────┐
         │ Auth Service│ │ User Service││ Product Service││ Order Service  │ │ Email Notification │
         │ Spring Boot │ │ Spring Boot ││ Micronaut      ││ Spring Boot    │ │ Service            │
         └──────┬──────┘ └──────┬──────┘└────────────────┘└────────────────┘ └────────────────────┘
                ▼               ▼
         ┌─────────────┐ ┌─────────────┐
         │ Redis Auth  │ │ DataBase    │
         │ Cache       │ │ PostgreSql  │
         └─────────────┘ └─────────────┘

Additional Services:

- Cart Service (Spring WebFlux) → Redis Cart Cache / Redis Streams
- Delivery Service (Spring Boot) → Courier API / MariaDB
- Review Service (Kotlin Spring) → MariaDB
- Payment Service → External Payment Provider / MySQL → RabbitMQ
- Inventory Service (Spring Boot) → Order Database (PostgreSQL)
- Analytics Service → ClickHouse
- Pricing Service → PostgreSQL
- Search Service → Elasticsearch

---

## Technologies

**Backend:**

- Java 17
- Spring Boot 3.2
- Spring WebFlux
- Spring Security
- Spring Data JPA
- PostgreSQL / H2 (for testing)
- Lombok

**Frontend:**

- React 18
- React Router
- Axios / Fetch
- Tailwind CSS (or other UI framework)

**Infrastructure:**

- Docker / Docker Compose
- Git / GitHub

---

## Microservices

| Microservice      | Description                           | Status            |
|-------------------|---------------------------------------|-------------------|
| `auth-service`    | User authentication and authorization | ✅ Ready           |
| `product-service` | Product management                    | ✅ Ready           |
| `order-service`   | Order processing                      | ⚠️ In development |
| `payment-service` | Payment processing                    | ⚠️ In development |
| `api-gateway`     | Single entry point for all requests   | ✅ Ready           |
| `frontend`        | React app for user interaction        | ✅ Ready           |

---

## Installation & Running

### Local Setup

1. Clone the repository:

```bash
git clone https://github.com/yourusername/marketplace.git
cd marketplace
```

2. Run backend microservices (each in /backend/{service} folder):

```bash
cd backend/auth-service
./mvnw spring-boot:run

cd ../product-service
./mvnw spring-boot:run
# Repeat for other services
```

3. Run frontend:

```bash 
   cd frontend
   npm install
   npm start
```

The application will be available at: http://localhost:3000

---

### Docker

Build Docker images:

```bash 
docker-compose build
```

Start all services:

```bash 
docker-compose up
```

Stop all services:

```bash 
docker-compose down
```

---

## Project Structure
    marketplace/ 
    ├── backend/
    │   ├── auth-service/
    │   ├── product-service/
    │   ├── order-service/
    │   ├── payment-service/
    │   └── api-gateway/
    └── frontend/
        ├── login/
        
---

## TODO / Future Plans

- Complete order-service development

- Complete payment-service development

- Add tests for backend services

- Set up CI/CD for automatic deployment

- Integrate external payment systems
