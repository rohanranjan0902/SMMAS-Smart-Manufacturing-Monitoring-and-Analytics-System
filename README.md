<<<<<<< HEAD
# Smart Manufacturing Monitoring & Analytics System (SMMAS)

Monorepo with Spring Boot backend and placeholder frontend.

## Structure
- backend/ (Java 17, Spring Boot)
- frontend/ (placeholder)

## Quick start (Docker)
- docker-compose up --build

## Manual backend run
- Set DB in backend/src/main/resources/application.properties
- mvn spring-boot:run

## API
- POST /api/sensors/data
- GET /api/machine/{id}/latest
- GET /api/analytics/report
- POST /api/auth/login

JWT: Bearer token in Authorization header.
=======
# SMMAS-Smart-Manufacturing-Monitoring-and-Analytics-System
>>>>>>> c19caa17f9bf8494d60fbbfcb734ce90809c6b11
