# 📦 Distributed Task Scheduler (Microservices)

A **cloud-ready distributed task scheduling system** built using **Spring Boot microservices**, **PostgreSQL (Supabase)**, **JWT authentication**, and **Docker Compose**.

This project demonstrates real-world backend engineering concepts like:
- Microservice architecture
- Centralized authentication
- Distributed task execution
- Cloud database integration
- Dockerized deployment

---

## 🧩 Architecture Overview

Client
│
▼
Auth Service ── JWT ──► Task Service ──► Worker Service
│
▼
PostgreSQL (Supabase)

---

## 🛠 Tech Stack

### Backend
- Java 21
- Spring Boot 4.x
- Spring Data JPA
- Spring Security + JWT
- Hibernate ORM

### Database
- PostgreSQL (Supabase – Free Tier)

### DevOps
- Docker
- Docker Compose

### Build Tool
- Maven

---

## 🔧 Microservices Breakdown

### 🔐 Auth Service (`auth-service`)
- Handles authentication & authorization
- Issues JWT access & refresh tokens
- Secures endpoints using Spring Security
- Runs on **port 8084**

### 📋 Task Service (`task-service`)
- Manages task creation & scheduling
- Stores task metadata in PostgreSQL
- Exposes REST APIs for task lifecycle
- Runs on **port 8082**

### ⚙️ Worker Service (`worker-service`)
- Executes scheduled tasks
- Pulls tasks from DB
- Handles retries & execution status
- Runs on **port 8083**

---

## 🗄 Database (Supabase)

- Fully managed PostgreSQL
- Free tier (ideal for development & demos)
- Remote access enabled
- SSL enforced

**JDBC URL format:**
jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require

---

## 📁 Project Structure

Distributed-task-scheduler/
│
├── auth-service/
│ ├── src/main/java
│ ├── application.yml
│ ├── Dockerfile
│ └── .env
│
├── task-service/
│ ├── src/main/java
│ ├── application.yml
│ ├── Dockerfile
│ └── .env
│
├── worker-service/
│ ├── src/main/java
│ ├── application.yml
│ ├── Dockerfile
│ └── .env
│
├── docker-compose.yml
└── README.md

---

## ⚙️ Environment Variables

Each service loads environment variables from a `.env` file.

### Example `.env`

DB_URL=jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:5432/postgres?sslmode=require
DB_USERNAME=postgres
DB_PASSWORD=your_password_here

SERVER_PORT=8083
JWT_SECRET=superStrongJwtSecretKey

> ⚠️ Never commit `.env` files to GitHub

---

## 🚀 Running the Project (Docker)

### Prerequisites
- Java 21
- Docker & Docker Compose
- Maven

### Start all services

docker compose up --build

### Service URLs

| Service | URL |
|-------|-----|
| Auth Service | http://localhost:8084 |
| Task Service | http://localhost:8082 |
| Worker Service | http://localhost:8083 |

---

## 🔐 Security

- JWT-based authentication
- Access & refresh token support
- Spring Security filter chain
- Ready for role-based authorization

---

## 📌 Features Implemented

- Distributed microservices architecture
- Cloud PostgreSQL integration
- JWT authentication & authorization
- Task persistence
- Dockerized deployment
- Environment-based configuration
- Production-ready structure

---

## 📈 Future Enhancements

- Cron-based scheduling
- Task retry strategies
- Kafka-based messaging
- API Gateway
- Centralized logging
- Monitoring & metrics
- Admin dashboard UI

---

## 🧑‍💻 Author

**Sehaj Deep**  
Backend Developer | Java | Spring Boot | Distributed Systems

---

## ⭐ Final Notes

This project is designed to simulate **industry-grade backend systems** and is suitable for:
- Portfolio projects
- Interviews
- System design discussions
- Learning distributed systems
