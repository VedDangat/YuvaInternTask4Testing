# EDUSPHERE – Student Management Portal

A web-based Student Management Portal developed using **Java 26**, **Spring Boot 4**, **Spring MVC**, **Spring Security**, **Thymeleaf**, and **MySQL**. EDUSPHERE enables administrators to manage student records, courses, and academic results through a clean, responsive, and secured interface.

---

## Project Overview

EDUSPHERE centralizes academic record management by providing a unified platform for student profiles, course catalogs, and examination results with automated grade calculation and dashboard analytics.

As part of **Task 4 (Testing and Quality Assurance)**, the application underwent a structured verification cycle covering unit testing, repository integration testing, manual functional validation, security auditing, and Apache JMeter load testing.

---

## Architecture

```text
Web Browser (Thymeleaf Pages)
        │
        ▼
Spring Security (Authentication, BCrypt, CSRF)
        │
        ▼
Controller Layer (Spring MVC)
        │
        ▼
Service Layer (Business Logic & Grade Calculation)
        │
        ▼
Repository Layer (Spring Data JPA / Hibernate)
        │
        ▼
Database (MySQL for Application | H2 In-Memory for Repository Tests)
```

---

## Key Features

### 1. Admin Authentication & Security
- Secure administrator login backed by `AdminUserDetailsService` (`ADMIN` role).
- Password hashing using `BCryptPasswordEncoder`.
- Route protection redirecting unauthenticated requests to `/login`.
- CSRF protection with hidden `_csrf` tokens on login forms and hardened response headers (`X-Frame-Options: DENY`, `X-Content-Type-Options: nosniff`, `HttpOnly` session cookies).
- Session invalidation and logout handling.

### 2. Student Management
- Add, view, update, and delete student records.
- Search students by name, email, or phone number.
- Input validation for required fields and duplicate email prevention.

### 3. Course Management
- Add, view, update, and delete available courses.
- Validation against duplicate course names and course codes.

### 4. Result Management
- Record, view, update, and delete academic results for students.
- Validation for marks and total marks.
- Automated grade calculation based on configured grading rules.

### 5. Analytics Dashboard
- Summary counts for total students, courses, results, and enrollments.
- Academic performance statistics and grade/course-level analytics.

---

## Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Java 26** | Core programming language |
| **Spring Boot 4** | Backend application framework |
| **Spring MVC** | Web request routing and handling |
| **Spring Data JPA / Hibernate** | ORM and database persistence |
| **Spring Security** | Authentication, route protection, BCrypt, CSRF |
| **Thymeleaf** | Server-side HTML templating |
| **HTML5 / CSS3 / JavaScript** | Frontend structure, responsive styling, and interactions |
| **MySQL** | Primary relational database |
| **H2 Database** | In-memory database for `@DataJpaTest` integration tests |
| **Apache Maven** | Build automation and dependency management |
| **JUnit 5, Mockito, AssertJ, Spring Boot Test** | Automated unit and repository integration testing |
| **Apache JMeter 5.6.3** | Concurrent load and performance testing |

---

## Project Structure

```text
yuainternataske3/
├── src/
│   ├── main/
│   │   ├── java/com/yuva/studentportal/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── YuvaInternTask3Application.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── images/
│   │       ├── templates/
│   │       │   ├── students/
│   │       │   ├── courses/
│   │       │   ├── results/
│   │       │   ├── login.html
│   │       │   └── dashboard.html
│   │       └── application.properties
│   └── test/
│       └── java/com/yuva/studentportal/
│           ├── StudentServiceTest.java
│           ├── CourseServiceTest.java
│           ├── ResultServiceTest.java
│           ├── ResultGradeTest.java
│           └── RepositoryIntegrationTest.java
├── pom.xml
└── README.md
```

---

## Database Configuration

Create the MySQL database locally:

```sql
CREATE DATABASE yuva_student_portal;
```

Update `src/main/resources/application.properties`:

```properties
spring.application.name=Yuva-Student-Management-Portal
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/yuva_student_portal
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.thymeleaf.cache=false
server.error.include-message=always
```

> **Security Note:** Replace `YOUR_MYSQL_PASSWORD` with your local password and do not commit real database credentials to version control. Externalize secrets via environment variables and disable `server.error.include-message=always` before any production deployment.

---

## Installation & Execution

### Prerequisites
- Java JDK 26
- MySQL Server
- Apache Maven
- IntelliJ IDEA (or another Java IDE)
- Apache JMeter 5.6.3 *(optional, for reproducing load tests)*

### Setup Steps

1. **Clone the repository**
   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   cd yuainternataske3
   ```

2. **Configure MySQL**  
   Create the `yuva_student_portal` database and update `src/main/resources/application.properties`.

3. **Run automated tests**
   ```bash
   mvn clean test
   ```

4. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   *(Alternatively, run `YuvaInternTask3Application.java` directly from IntelliJ IDEA.)*

5. **Access the application**
   - Application root: `http://localhost:8080/`
   - Login page: `http://localhost:8080/login`

### Default Development Credentials

| Field | Value |
| :--- | :--- |
| **Username** | `Admin` |
| **Password** | `Admin123` |

> **Warning:** Change the default password immediately and load initial credentials from environment variables before deploying outside a local environment.

---

## Testing and Quality Assurance (Task 4)

A complete QA evaluation was executed on December 24, 2026 (`EDUSPHERE_Test_Report.pdf`, v1.1) across Windows (PowerShell) against `http://localhost:8080`.

### Overall Test Summary

| Test Area | Result | Status |
| :--- | :--- | :--- |
| **Automated Testing** | 22 / 22 tests passed (`BUILD SUCCESS` in 40.918 s) | Passed |
| **Functional Testing** | 23 manual test cases verified against MySQL | Passed |
| **Security Testing** | 9 checks passed directly; CSRF rejection verified via response analysis; 5 configuration findings logged | Completed with findings |
| **Performance Testing** | 350 requests across 3 load levels, 0% error rate | Completed |

### 1. Automated Unit & Integration Tests (`mvn clean test`)

| Test Class | Test Level | Total | Passed | Failed |
| :--- | :--- | :---: | :---: | :---: |
| `StudentServiceTest` | Unit (Mockito) | 8 | 8 | 0 |
| `CourseServiceTest` | Unit (Mockito) | 4 | 4 | 0 |
| `ResultServiceTest` | Unit (Mockito) | 6 | 6 | 0 |
| `ResultGradeTest` | Grade Logic | 1 | 1 | 0 |
| `RepositoryIntegrationTest` | Database Integration (`@DataJpaTest` + H2) | 3 | 3 | 0 |
| **Total** | | **22** | **22** | **0** |

**Repository Integration Test Cases:**
- `IT-01`: Save a student record and retrieve it by email — **Passed**
- `IT-02`: Save a course record and retrieve it by name — **Passed**
- `IT-03`: Delete a student record and confirm removal — **Passed**

### 2. Functional Testing
- **23 manual functional scenarios** were executed and confirmed on the live Spring Boot + MySQL setup across Authentication, Dashboard, Students, Courses, and Results modules.

### 3. Security Testing & Audit Findings

**Verified Controls (`ST-01` – `ST-10`):**
- Unauthenticated requests to `/dashboard`, `/students`, `/courses`, and `/results` return `HTTP 302` redirecting to `/login`.
- Invalid login attempts display an error message without exposing internal details.
- Accessing protected pages after logout redirects back to `/login`.
- Code review confirmed `BCryptPasswordEncoder` configuration and password hashing via `encode()` prior to persistence.
- Login form renders a hidden `_csrf` token; `POST /login` without a CSRF token was stopped prior to credential validation (redirecting to `/login` rather than `/login?error`).
- Security headers confirmed: `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, `no-store` cache control, and `HttpOnly` session cookies.

**Identified Findings (Required Before Production):**

| Finding | Severity | Recommended Action |
| :--- | :---: | :--- |
| Initial administrator password is hard-coded | **High** | Move to environment variable and rotate existing password |
| Database credentials stored in `application.properties` | **High** | Externalize via environment variables and keep out of Git |
| `server.error.include-message=always` enabled | **Medium** | Disable in production profiles |
| HTTPS not configured | **Medium** | Enable TLS/HTTPS prior to deployment |
| No granular role-based authorization rules | **Low** | Add role-based access rules when introducing additional user roles |

### 4. Performance Testing (Apache JMeter 5.6.3)

Load tests targeted `GET /login` using a **10-second ramp-up** and **10 loops per virtual user**:

| Metric | 5 Users (50 reqs) | 10 Users (100 reqs) | 20 Users (200 reqs) |
| :--- | :---: | :---: | :---: |
| **Average Response Time (ms)** | 19 | 14 | 25 |
| **Median (ms)** | 11 | 7 | 6 |
| **Min / Max (ms)** | 7 / 372 | 4 / 387 | 3 / 1002 |
| **90th Percentile (ms)** | 16 | 17 | 15 |
| **95th Percentile (ms)** | 16 | 28 | 46 |
| **99th Percentile (ms)** | 372 | 118 | 522 |
| **Std. Deviation (ms)** | 51.52 | 39.89 | 101.88 |
| **Throughput (req/s)** | 6.3 | 11.0 | 20.5 |
| **Error Rate** | **0%** | **0%** | **0%** |

> All 350 requests completed with **0% errors**. At 20 concurrent users, 95% of requests completed within 46 ms, while occasional tail spikes reached 1002 ms on the local test environment.

### 5. Issues Found & Resolved During QA

| Issue | Resolution | Status |
| :--- | :--- | :---: |
| Maven unable to locate `pom.xml` | Executed Maven commands from the project root directory | Resolved |
| `@DataJpaTest` package not found | Updated imports and test dependencies for Spring Boot 4 | Resolved |
| `semester` parameter type mismatch in `ResultRepository` | Updated parameter type to `String` to match the `Result` entity | Resolved |

---

## Useful Commands

| Command | Purpose |
| :--- | :--- |
| `mvn clean test` | Run all 22 automated unit and repository integration tests |
| `mvn spring-boot:run` | Start the Spring Boot application on port `8080` |
| `mvn dependency:tree` | Inspect resolved Maven dependencies |
| `Test-NetConnection localhost -Port 8080` | Verify local server reachability (PowerShell) |

---

## Limitations & Future Enhancements

### QA & Production Readiness Next Steps
- Remediate all high- and medium-severity security findings (environment-based secrets, HTTPS/TLS, production error handling).
- Explicitly verify `HTTP 403` for missing CSRF tokens by temporarily permitting `/error` during testing.
- Expand JMeter load testing to authenticated endpoints, MySQL-backed CRUD operations, and higher concurrency (50+ users).
- Add integration tests against a dedicated MySQL test container/database to complement H2 tests.
- Introduce cross-browser testing and automated UI tests.

### Planned Feature Enhancements
- Student self-service portal and login.
- Attendance tracking and course enrollment workflows.
- Exportable PDF academic transcripts and result reports.
- Automated email notifications.
- Multi-role access control (RBAC) for administrators, faculty, and students.
- Cloud deployment with automated CI/CD pipelines.

---

## Learning Outcomes

- Full-stack Java web development using Spring Boot 4, Spring MVC, Thymeleaf, and MySQL.
- Relational database modeling, Spring Data JPA repositories, and CRUD workflows.
- Web application security with Spring Security, BCrypt hashing, and CSRF protection.
- Automated unit and database integration testing with JUnit 5, Mockito, AssertJ, and H2.
- Concurrent load testing and latency percentile analysis using Apache JMeter.
- Structured QA documentation, security auditing, risk assessment, and defect resolution.

---

## Author

**Ved Kishor Dangat**  
B.Tech – Computer Science and Engineering  
MIT World Peace University, Pune  

**Internship:** Yuva Internship Program  
**Project:** Student Management Portal – EDUSPHERE  

---

## License

This project was developed for educational and internship purposes.
