# Tool-103 Compliance Score Leaderboard

Backend work for Java Developer 1 responsibilities:
- Spring Boot setup
- Service layer
- JWT auth and RBAC
- Docker Compose stack
- Data seeder

## Project structure

- `backend/` Spring Boot 3 + Java 17
- `ai-service/` minimal Flask service placeholder
- `frontend/` minimal frontend placeholder
- `docker-compose.yml` full local stack

## Prerequisites

- Java 17
- Maven 3.9+
- Docker Desktop

## Setup

1. Copy env file:
   - Windows PowerShell: `Copy-Item .env.example .env`
2. Start full stack:
   - `docker compose up --build`
3. Check services:
   - Backend health: `http://localhost:8080/actuator/health`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - AI health: `http://localhost:5000/health`
   - Frontend: `http://localhost`

## Auth endpoints

- `POST /auth/register`
- `POST /auth/login`
- `POST /auth/refresh`

## Record endpoints

- `GET /api/records/all` (ROLE_USER or ROLE_ADMIN)
- `GET /api/records/{id}` (ROLE_USER or ROLE_ADMIN)
- `POST /api/records/create` (ROLE_ADMIN)

## Demo data

On startup, the backend seeds 30 records if fewer than 30 exist.
