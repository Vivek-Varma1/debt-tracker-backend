# Multi-User Debt Tracking System (Backend)

A Spring Boot backend application for managing borrowers, loans, partial payments, 
and outstanding balances with user-based data isolation.

## Features
- User authentication (JWT)
- Borrower management per user
- Multiple loans per borrower
- Partial payments with accurate outstanding calculation
- RESTful APIs

## Tech Stack
- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven

## Project Structure
- Controller layer for APIs
- Service layer for business logic
- Repository layer for DB access
- DTO-based request/response mapping

## How to Run
```bash
./mvnw spring-boot:run

## Environment Variables
- DB_PASSWORD
- USERNAME
-PASSWORD
