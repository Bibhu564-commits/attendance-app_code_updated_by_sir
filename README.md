# AttendX — Attendance Management System

A Spring Boot MVC application with Thymeleaf and MySQL for managing student/employee attendance.

## Tech Stack

- **Backend:** Spring Boot 3.2, Spring MVC, Spring Security 6
- **Frontend:** Thymeleaf, HTML/CSS/JS
- **Database:** MySQL
- **ORM:** Spring Data JPA / Hibernate
- **Build:** Maven

---

## Project Structure

```
attendance-app/
├── src/main/java/com/attendance/
│   ├── AttendanceApplication.java
│   ├── config/
│   │   └── SecurityConfig.java          # Spring Security setup
│   ├── controller/
│   │   ├── AuthController.java          # /auth/login, /auth/register
│   │   └── DashboardController.java     # /dashboard, /attendance/*
│   ├── model/
│   │   ├── User.java                    # User entity (STUDENT/TEACHER/ADMIN)
│   │   ├── Attendance.java              # Attendance entity
│   │   └── RegisterDTO.java             # Registration form DTO
│   ├── repository/
│   │   ├── UserRepository.java
│   │   └── AttendanceRepository.java
│   └── service/
│       ├── UserService.java
│       ├── AttendanceService.java
│       └── CustomUserDetailsService.java
│
└── src/main/resources/
    ├── application.properties            # MySQL config
    ├── static/
    │   ├── css/style.css
    │   └── js/app.js
    └── templates/
        ├── fragments.html                # Shared navbar/head
        ├── auth/
        │   ├── login.html
        │   └── register.html
        └── attendance/
            ├── dashboard.html
            ├── mark.html
            └── history.html
```

---

## Setup Instructions

### 1. Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.0+

### 2. Create MySQL Database

```sql
CREATE DATABASE attendance_db;
```

### 3. Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### 4. Run the Application

```bash
cd attendance-app
mvn spring-boot:run
```

App starts at: **http://localhost:8080**

---

## Features

### Authentication
- **Register** at `/auth/register` — choose role: Student, Teacher, or Admin
- **Login** at `/auth/login` — email + password
- Passwords encrypted with BCrypt
- Session-based auth with Spring Security

### Student Features
- Dashboard with attendance stats (total, present, absent, percentage)
- Animated progress bar showing attendance rate
- View attendance history with date range filter

### Teacher / Admin Features
- Dashboard showing today's class attendance summary
- Mark attendance page — toggle present/absent per student
- Add subject label for each session
- View all student attendance records

### Roles
| Role | Can Mark | Can View Own | Can View All |
|------|----------|--------------|--------------|
| STUDENT | ✗ | ✓ | ✗ |
| TEACHER | ✓ | ✓ | ✓ |
| ADMIN | ✓ | ✓ | ✓ |

---

## Default URLs

| Path | Description |
|------|-------------|
| `/auth/login` | Login page |
| `/auth/register` | Register page |
| `/dashboard` | Main dashboard |
| `/attendance/mark` | Mark attendance (Teacher/Admin) |
| `/attendance/history` | View attendance history |
| `/auth/logout` | Logout |
