# Deadline Tracker

A Spring Boot + MySQL REST API with a simple HTML/JS frontend to track assignment deadlines.

## Tech Stack
- Java 21
- Spring Boot 3.3 (Web, Data JPA, Validation)
- MySQL
- Maven
- Vanilla HTML/CSS/JS frontend

## Features
- Add, view, update, delete assignments
- Filter by status (PENDING / IN_PROGRESS / DONE)
- Filter by subject
- "Due this week" view
- Priority levels (LOW / MEDIUM / HIGH)

## How to Run

1. Make sure MySQL is running.
2. Open `src/main/resources/application.properties` and set your MySQL password.
3. Open this project folder in IntelliJ IDEA.
4. Let Maven download dependencies (automatic on project open).
5. Run `DeadlineTrackerApplication.java`.
6. Open your browser at: http://localhost:8080

The database `deadline_tracker` and its tables are created automatically on first run.
<img width="947" height="412" alt="Screenshot 2026-07-03 201513" src="https://github.com/user-attachments/assets/6d97c4cd-f710-414a-b462-62bade090b7a" />
<img width="629" height="139" alt="Screenshot 2026-07-03 201629" src="https://github.com/user-attachments/assets/247d93c4-5225-45bb-9fb3-78eabd6fd047" />


## API Endpoints

| Method | Endpoint                          | Description                  |
|--------|------------------------------------|-------------------------------|
| GET    | /api/assignments                  | Get all assignments           |
| GET    | /api/assignments/{id}             | Get one assignment            |
| GET    | /api/assignments?status=PENDING   | Filter by status              |
| GET    | /api/assignments?subject=DBMS     | Filter by subject             |
| GET    | /api/assignments/due-this-week    | Assignments due in next 7 days|
| POST   | /api/assignments                  | Create new assignment         |
| PUT    | /api/assignments/{id}             | Update assignment             |
| DELETE | /api/assignments/{id}             | Delete assignment             |

## What I Learned
- Spring Data JPA vs raw JDBC (from CampuSphere project)
- Building REST APIs with Spring Boot
- Request validation with `@Valid`
- Connecting a vanilla JS frontend to a Spring Boot backend
