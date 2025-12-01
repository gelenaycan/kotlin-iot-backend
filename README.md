# IoT Wells Monitoring – Kotlin/Ktor + PostgreSQL + Vue 3

This is a small full-stack project I built to improve my skills with Kotlin, Ktor, PostgreSQL, Docker, and Vue 3.  
The goal is simple: manage a list of wells (name, location, status, pressure, temperature) via a REST API and display them on a minimal dashboard.

It is not a full product.  
It's just a clean, realistic practice project where I tried to cover:
- backend API
- PostgreSQL integration
- frontend that consumes the API
- Docker + docker-compose
- basic environment-based configuration

-----------------------------------------------------------------------

## Tech Stack

Backend:
- Kotlin
- Ktor
- Exposed ORM
- PostgreSQL
- HikariCP
- Gradle

Frontend:
- Vue 3
- Vite

Dev/Infra:
- Dockerfile (backend)
- docker-compose (backend + DB)

-----------------------------------------------------------------------

## Running the Backend

Local (without Docker):
    cd backend
    ./gradlew run

Backend runs on:
    http://localhost:8080

-----------------------------------------------------------------------

## Running With Docker Compose

At the project root:

    docker compose up

This will start:
- PostgreSQL container
- Ktor backend container

Backend will automatically read DB credentials from environment variables.

-----------------------------------------------------------------------

## Running the Frontend

    cd frontend
    npm install
    npm run dev

Frontend runs on:
    http://localhost:5173

-----------------------------------------------------------------------

## API Endpoints

    GET    /wells
    GET    /wells/{id}
    POST   /wells
    PUT    /wells/{id}
    DELETE /wells/{id}

-----------------------------------------------------------------------

## Project Structure

    backend/    → Kotlin/Ktor API
    frontend/   → Vue 3 interface

-----------------------------------------------------------------------

## Dockerfile (backend)

Place inside backend/:

    FROM eclipse-temurin:17-jdk-alpine

    WORKDIR /app

    COPY . .
    RUN chmod +x ./gradlew

    EXPOSE 8080

    CMD ["./gradlew", "run", "--no-daemon"]

-----------------------------------------------------------------------

## docker-compose.yml

Place at the project root:

    services:
      db:
        image: postgres:16-alpine
        environment:
          POSTGRES_DB: backend_db
          POSTGRES_USER: backend_user
          POSTGRES_PASSWORD: backend_pass
        # If port 5555 is busy, comment this out:
        # ports:
        #   - "5555:5432"
        volumes:
          - db_data:/var/lib/postgresql/data

      backend:
        build: ./backend
        depends_on:
          - db
        environment:
          JDBC_DATABASE_URL: jdbc:postgresql://db:5432/backend_db
          JDBC_DATABASE_USERNAME: backend_user
          JDBC_DATABASE_PASSWORD: backend_pass
        ports:
          - "8080:8080"

    volumes:
      db_data:

-----------------------------------------------------------------------

## Notes

This project helped me practice:
- setting up a simple Ktor backend
- using Exposed with PostgreSQL
- creating a small REST API
- displaying backend data in a Vue component
- using Docker and docker-compose with env variable configuration
- understanding Docker networking and container-to-container communication

I will continue improving it over time, but for now it serves as a clean full-stack practice example.
