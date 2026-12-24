# Yuva Student Management Portal

A web-based Student Management Portal developed as part of Yuva Internship Task 3. The application helps administrators manage student information, courses, and academic results through a simple and user-friendly dashboard.

## Project Overview

The Yuva Student Management Portal is designed to simplify academic record management. It provides a centralized platform where an administrator can securely log in and perform student, course, and result management operations.

The application uses Spring Boot for backend development, Thymeleaf for server-side page rendering, and MySQL for database management.

## Technologies Used

### Backend
- Java 26
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Spring Security

### Frontend
- HTML5
- CSS3
- JavaScript
- Thymeleaf

### Database
- MySQL

### Development Tools
- IntelliJ IDEA
- Apache Maven
- MySQL Workbench
- Git and GitHub

## Features

### 1. Admin Authentication
- Secure administrator login.
- Password encryption using BCrypt.
- Session-based authentication.
- Logout functionality.

### 2. Student Management
- Add new student records.
- View all registered students.
- Update student information.
- Delete student records.
- Search students by name or email.

### 3. Course Management
- Add new courses.
- View available courses.
- Edit course details.
- Delete courses.

### 4. Result Management
- Add student examination results.
- View academic results.
- Update result information.
- Delete result records.
- Automatically calculate grades based on marks.

### 5. Dashboard
- Display total number of students.
- Display total number of courses.
- Display total number of results.
- Quick navigation to different management modules.

### 6. User Interface
- Clean and modern dashboard.
- Responsive layout.
- Easy navigation.
- Interactive forms and validation.
- Search and confirmation features.

## Project Structure

```text
yuainternataske3/
│
├── src/
│   ├── main/
│   │   ├── java/com/yuva/studentportal/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── YuvaInternTask3Application.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── students/
│   │       │   ├── courses/
│   │       │   ├── results/
│   │       │   ├── login.html
│   │       │   └── dashboard.html
│   │       │
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── images/
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── README.md
```

## Database Configuration

The application uses MySQL.

### Step 1: Create Database

Execute the following SQL command in MySQL Workbench:

```sql
CREATE DATABASE yuva_student_portal;
```

### Step 2: Configure application.properties

Update the database credentials in:

`src/main/resources/application.properties`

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

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

Hibernate automatically creates and updates the required database tables based on the entity classes.

## Admin Login

The application initializes an administrator account automatically if it does not already exist.

| Field | Value |
|---|---|
| Username | Admin |
| Password | Admin123 |

**Note:** These are development credentials. Change the password before deploying the application.

## How to Run the Project

### Prerequisites

Make sure the following software is installed:

- Java JDK 26
- IntelliJ IDEA
- MySQL Server
- Apache Maven

### Steps

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Open the project**

Open the project folder in IntelliJ IDEA.

**3. Configure MySQL**

Create the database and update the credentials in `application.properties`.

**4. Build the project**

```bash
mvn clean install
```

**5. Run the application**

```bash
mvn spring-boot:run
```

Alternatively, run `YuvaInternTask3Application.java` directly from IntelliJ IDEA.

**6. Open the application**

Visit:

```text
http://localhost:8080
```

Log in using the administrator credentials.

## Application Modules

| Module | Operations |
|---|---|
| Admin | Login and Logout |
| Students | Add, View, Edit, Delete, Search |
| Courses | Add, View, Edit, Delete |
| Results | Add, View, Edit, Delete |
| Dashboard | Statistics and Navigation |

## Future Enhancements

- Student course enrollment management.
- Advanced search and filtering.
- Student profile management.
- Export academic reports to PDF and Excel.
- Improved role-based access control.
- Enhanced dashboard analytics.

## Internship Details

**Internship:** Yuva Internship

**Task:** Task 3 – Student Management Portal

**Project Type:** Full Stack Web Application

**Developer:** Ved Dangat

## Conclusion

The Yuva Student Management Portal demonstrates the practical implementation of Java-based full-stack web development using Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, Spring Security, and MySQL.

The project provides a centralized platform for managing student records, courses, and academic results efficiently.
