<h1 align="center">🎓 E-Learning Platform</h1>

<p align="center">
  <i>A full-stack E-Learning Management System built with Java, Spring Boot, Thymeleaf, and MySQL.</i>
</p>

<p align="center">
  <a href="https://elearning-project-3lch.onrender.com/"><strong>🌐 Live Project</strong></a>
</p>

---

## 📌 Overview
This project is a role-based **E-Learning Management System** built with **Spring Boot 3**, **Spring Security**, **Spring Data JPA**, **Thymeleaf**, and **MySQL**. It enables administrators, instructors, and students to manage courses, lessons, study materials, enrollments, quizzes, certificates, announcements, discussions, and course feedback.

### Key Features
- **Course & Lesson Management**: Create, edit, delete, and search courses and lessons.
- **Study Materials**: Add, filter, search, and manage course materials (videos, documents, links) by category and tags.
- **Enrollment System**: Enroll in courses and track or update enrollment statuses.
- **Quizzes & Questions**: Create quizzes and questions, attempt quizzes, and view results.
- **Certificates**: Issue and view course completion certificates with unique codes and expiration dates.
- **Announcements & Discussions**: Publish announcements and participate in discussion threads.
- **Course Feedback**: Submit and review course feedback.
- **Role-Based Access Control**: Supports `ADMIN`, `INSTRUCTOR`, `STUDENT`, and `USER` roles with `BCryptPasswordEncoder` password hashing and CSRF protection.
- **Profile & User Management**: Register accounts, update personal profiles, and manage user roles (`ADMIN`).

---

## 🌐 Live Demo
- **Deployed App:** [https://elearning-project-3lch.onrender.com/](https://elearning-project-3lch.onrender.com/)

---

## ⚙️ Tech Stack
- **Backend**: Java 17, Spring Boot 3.3.5 (Web, Data JPA, Security, Validation)
- **Frontend**: HTML5, CSS3, Thymeleaf (`thymeleaf-extras-springsecurity6`)
- **Database**: MySQL (`mysql-connector-j`)
- **Build & Deployment**: Maven (`./mvnw` wrapper), Docker (`eclipse-temurin:21` multi-stage build), Render

---

## 🛠️ Installation & Setup

### Prerequisites
- Java 17+ (or Docker)
- MySQL 8+
- Maven (optional — `./mvnw` wrapper is included)

### 1. Clone the Repository
```bash
git clone https://github.com/ritesh3101999/elearning-project.git
cd elearning-project
```

### 2. Database Configuration
Create a MySQL database:
```sql
CREATE DATABASE elearning_db;
```

`src/main/resources/application.properties` reads database and server settings from environment variables with local defaults:

| Variable | Default | Description |
|---|---|---|
| `PORT` | `8080` | Server port |
| `DB_URL` | `jdbc:mysql://localhost:3306/elearning_db` | MySQL JDBC URL |
| `DB_USERNAME` | `root` | Database username |
| `DB_PASSWORD` | *(empty)* | Database password |

Set them in your shell before running:
```bash
export DB_URL="jdbc:mysql://localhost:3306/elearning_db"
export DB_USERNAME="your_username"
export DB_PASSWORD="your_password"
```

### 3. Run Locally with Maven
```bash
./mvnw spring-boot:run
```
Then open `http://localhost:8080` in your browser (unauthenticated users are redirected to `/users/login`, where new accounts can be registered via `/users/register`).

### 4. Run with Docker (Optional)
```bash
docker build -t elearning-app .
docker run -p 8080:8080 \
  -e DB_URL="jdbc:mysql://host.docker.internal:3306/elearning_db" \
  -e DB_USERNAME="your_username" \
  -e DB_PASSWORD="your_password" \
  elearning-app
```

---

## 📚 Pages & Functionality
| Route | Description | Access |
|---|---|---|
| `/users/register`, `/users/login` | Account registration and login | Public |
| `/home` | Main dashboard | Authenticated users |
| `/courses` | Browse & search courses (`ADMIN`/`INSTRUCTOR` can add, edit, delete) | `STUDENT`, `INSTRUCTOR`, `ADMIN` |
| `/lesson` | View lessons (`ADMIN`/`INSTRUCTOR` can add, edit, delete) | Authenticated (`ADMIN`/`INSTRUCTOR` for edits) |
| `/materials` | View, filter, and search materials (`ADMIN`/`INSTRUCTOR` can add, delete) | Authenticated (`ADMIN`/`INSTRUCTOR` for add) |
| `/enrollments` | View and manage course enrollments | `STUDENT`, `INSTRUCTOR`, `ADMIN` |
| `/quizzes/select`, `/quizzes` | Attempt quizzes (`ADMIN`/`INSTRUCTOR` manage quizzes & questions) | Authenticated (`ADMIN`/`INSTRUCTOR` for management) |
| `/certificates` | View earned certificates (`ADMIN`/`INSTRUCTOR` can generate) | Authenticated (`ADMIN`/`INSTRUCTOR` for generate) |
| `/announcements` | View announcements (`ADMIN`/`INSTRUCTOR` can create/delete) | Authenticated (`ADMIN`/`INSTRUCTOR` for edits) |
| `/discussion` | View, create, edit, and delete discussion threads | Authenticated users |
| `/feedback` | Submit and view feedback (`ADMIN`/`INSTRUCTOR` can delete) | Authenticated (`ADMIN`/`INSTRUCTOR` for delete) |
| `/profile` | View and update user profile | Authenticated users |
| `/users/list`, `/roles/editRole/{id}` | Manage users and assign roles | `ADMIN` |

---

## 🛡️ Security Features
- **Role-Based Access Control (RBAC)** configured via Spring Security (`SecurityConfig`) and `@PreAuthorize` method security.
- **Session & Form Authentication** with custom login/logout handling and access-denied redirection (`/error/access-denied`).
- **CSRF Protection** enabled on state-changing requests.
- **Password Hashing** using `BCryptPasswordEncoder`.

---

## 📦 Project Structure
```text
├── Dockerfile
├── pom.xml
├── mvnw / mvnw.cmd
└── src/main/
    ├── java/com/elearning/
    │   ├── ElearningApplication.java
    │   ├── RoleSetting.java          # Seeds default roles on startup
    │   ├── Controller/               # Spring MVC controllers (Courses, Lessons, Quizzes, etc.)
    │   ├── Entity/                   # JPA entities (User, Role, Course, Lesson, Material, Quiz, etc.)
    │   ├── Repository/               # Spring Data JPA repositories
    │   ├── Service/                  # Business logic layer
    │   └── Security/                 # Spring Security configuration
    └── resources/
        ├── templates/                # Thymeleaf HTML templates
        └── application.properties    # Server, JPA, and datasource config
```
