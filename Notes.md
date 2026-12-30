# Learning Notes

## 2026-12-30 - Week 2: Containerized the App

**Built:**
Containerized the App using Dockerfile and ran it successfully

**Problems:**
None

**Fix:**
N/A

**Learned:**
Learned containerizing the App, connecting to PostgreSQL running on another container

## 2026-12-29 - Week 2: Switch application from H2 to PostgreSQL

**Built:** 
Switched the application to use PostgreSQL from H2

**Problems**
Application threw PostgreSQL driver not found when starting the application

**Fix**
Reload and restart the application

**Learned:**
Running SQL queries in PostgreSQL commandline prompt. Prompt changes from payments=# to payments-# if it waits for more input


## 2026-12-10 — Week 2: Docker + PostgreSQL

**Built:** Installed Docker Desktop and ran PostgreSQL 17 in a container for local development.

**Commands:**
```bash
docker --version
docker run hello-world
docker run --name payments-db -e POSTGRES_USER=payments -e POSTGRES_PASSWORD=payments -e POSTGRES_DB=payments -p 5432:5432 -v payments-data:/var/lib/postgresql/data -d postgres:17
docker ps
docker exec -it payments-db psql -U payments -d payments
```

**Problem:**
None

**Fix:**
N/A

**Learned:**
- A named volume (`-v payments-data:...`) keeps the data when the container is removed
- `docker start payments-db` restarts the existing container; no need to run `docker run` again

## 2026-11-05 — Validation & exception handling
- **Built:** Bean Validation on CreatePaymentRequest; @RestControllerAdvice with ProblemDetail responses
- **Broke:** GET /payments/9999 returned 500 — "9999" isn't a valid UUID, so MethodArgumentTypeMismatchException fell through to the catch-all handler
- **Fixed:** Added a handler for MethodArgumentTypeMismatchException → 400 with a clear message

## 2026-11-05 — Project setup & first push
- **Built:** Spring Boot 3 / Java 21 project; Payments REST API (create, get, list) with record DTOs
- **Broke:** `git status` failed — "not a git repository"
- **Fixed:** Ran `git init` in the project root first