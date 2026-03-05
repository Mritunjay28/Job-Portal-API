# 🏢 Job Portal REST API

A production-ready, role-based REST API built with Spring Boot for managing job postings and applications. Employers can post and manage jobs, while candidates can browse and apply — all secured with JWT authentication.

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Java 22 | Core language |
| Spring Boot 4.x | Application framework |
| Spring Security | Authentication & Authorization |
| JWT (jjwt 0.12.6) | Stateless token-based auth |
| Spring Data JPA + Hibernate | ORM & database access |
| MySQL | Relational database |
| Lombok | Boilerplate reduction |
| Swagger / OpenAPI 3.0 | API documentation |

---

## ✨ Features

- ✅ JWT Authentication — register, login, and access protected endpoints
- ✅ Role-based Access Control (RBAC) — `EMPLOYER` and `CANDIDATE` roles
- ✅ Employers can post, view, and delete job listings
- ✅ Candidates can browse all jobs and apply
- ✅ Employers can view all applicants for their job postings
- ✅ Application status tracking (`PENDING` / `ACCEPTED` / `REJECTED`)
- ✅ Global exception handling with clean JSON error responses
- ✅ Swagger UI for interactive API documentation

---

## 📁 Project Structure

```
src/main/java/com/app/Job_Portal_API/
├── controller/
│   ├── AuthenticateController.java
│   ├── JobController.java
│   ├── ApplicationController.java
│   └── WebsiteController.java
├── dto/
│   ├── AuthRequest.java
│   └── JobRequest.java
├── entity/
│   ├── User.java
│   ├── Job.java
│   └── Application.java
├── repository/
│   ├── UserRepository.java
│   ├── JobRepository.java
│   └── ApplicationRepository.java
├── security/
│   ├── JwtUtil.java
│   ├── AuthTokenFilter.java
│   ├── AuthEntryPointJwt.java
│   └── WebSecurityConfig.java
├── service/
│   ├── CustomUserDetailService.java
│   ├── JobService.java
│   └── ApplicationService.java
└── exception/
    └── GlobalExceptionHandler.java
```

---

## 🗄️ Database Design

```
User (id, username, password, role)
    │
    ├── Job (id, title, description, salary, requiredCandidate, criteria, postedBy)
    │       │
    │       └── Application (id, job_id, appliedBy, status, appliedAt)
```

---

## 🚀 How to Run

### Prerequisites
- Java 22+
- MySQL 8+
- Maven

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/Job-Portal-API.git
cd Job-Portal-API
```

**2. Create MySQL database**
```sql
CREATE DATABASE job_api;
```

**3. Configure `application.properties`**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_api
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update

jwt.secret=your_secret_key_minimum_32_characters
jwt.expiration=3600000
```

**4. Run the application**
```bash
mvn spring-boot:run
```

**5. Access Swagger UI**
```
http://localhost:8080/swagger-ui/index.html
```

---

## 📡 API Endpoints

### 🔓 Auth (Public)

| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/v1/auth/signup` | Register as EMPLOYER or CANDIDATE |
| POST | `/api/v1/auth/signin` | Login and receive JWT token |

**Signup Request Body:**
```json
{
  "username": "employer1",
  "password": "yourpassword",
  "role": "EMPLOYER"
}
```

**Signin Response:**
```json
"eyJhbGciOiJIUzUxMiJ9..."
```

---

### 💼 Jobs

| Method | URL | Role | Description |
|--------|-----|------|-------------|
| POST | `/api/v1/jobs` | EMPLOYER | Post a new job |
| GET | `/api/v1/jobs` | ANY | Get all job listings |
| GET | `/api/v1/jobs/my` | EMPLOYER | Get jobs posted by me |
| DELETE | `/api/v1/jobs/{id}` | EMPLOYER | Delete a job |

**Create Job Request Body:**
```json
{
  "title": "Java Backend Developer",
  "description": "Spring Boot experience required",
  "salary": 600000,
  "requiredCandidate": 3,
  "criteria": "Spring Boot, REST API, MySQL"
}
```

---

### 📋 Applications

| Method | URL | Role | Description |
|--------|-----|------|-------------|
| POST | `/api/v1/applications/{jobId}` | CANDIDATE | Apply to a job |
| GET | `/api/v1/applications/my` | CANDIDATE | View my applications |
| GET | `/api/v1/applications/job/{jobId}` | EMPLOYER | View applicants for a job |

---

## 🔐 Authentication Guide

All protected endpoints require a JWT token in the request header:

```
Authorization: Bearer <your_jwt_token>
```

**In Swagger UI:**
1. Login via `/api/v1/auth/signin`
2. Copy the token from response
3. Click the **Authorize 🔒** button at the top
4. Enter: `Bearer <your_token>`
5. All protected endpoints are now unlocked

---

## 📝 Sample Test Flow

```
1. POST /api/v1/auth/signup  → Register as EMPLOYER
2. POST /api/v1/auth/signup  → Register as CANDIDATE
3. POST /api/v1/auth/signin  → Login as EMPLOYER → copy token
4. POST /api/v1/jobs         → Post a job (employer token)
5. POST /api/v1/auth/signin  → Login as CANDIDATE → copy token
6. GET  /api/v1/jobs         → Browse all jobs (candidate token)
7. POST /api/v1/applications/1 → Apply to job (candidate token)
8. GET  /api/v1/applications/job/1 → View applicants (employer token)
```

---

## 👨‍💻 Author

**Mritujay Senapati**  
 
[GitHub](https://github.com/Mritunjay28) | [LinkedIn](https://linkedin.com/in/mritunjay-senapati)
