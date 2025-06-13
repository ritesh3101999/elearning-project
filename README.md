
# 🎓 E-Learning Platform  
*A Java-based Spring Boot application with Thymeleaf for managing courses, enrollments, and user roles.*

---

## 📌 Overview  
This project is a full-stack **E-Learning Management System** built with **Java (Spring Boot)** and **Thymeleaf**. It supports role-based access control (USER, ADMIN, INSTRUCTOR) for managing courses, lessons, study materials, and user enrollments.  

**Key Features:**  
- **Course Management**: Add, edit, delete, and search courses.  
- **Enrollment System**: Track user enrollments and update statuses.  
- **Lesson & Material Repository**: Organize lessons and upload study materials (videos, files, links).  
- **User Roles**: Role-based authentication (ADMIN, INSTRUCTOR, USER).  
- **Profile Management**: Update personal information.  
- **Secure Authentication**: Spring Security for login/logout and role-based access.  

---

## ⚙️ Technologies Used  
- **Backend**: Java 17, Spring Boot (Spring Data JPA, Spring Security)  
- **Frontend**: HTML5, CSS3, Thymeleaf  
- **Database**: MySQL  
- **Build Tool**: Maven  
- **Dependencies**:  
  ```xml
  <!-- In `pom.xml` -->
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
  </dependency>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
  </dependency>
  <dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
  </dependency>
  ```

---

## 🛠️ Installation & Setup  
1. **Clone the Repository**  
   ```bash
   git clone https://github.com/your-username/elearning-app.git
   cd elearning-app
   ```

2. **Database Configuration**  
   - Create a MySQL database:  
     ```sql
     CREATE DATABASE elearning_db;
     ```
   - Update database credentials in `application.properties`:  
     ```properties
     spring.datasource.url=jdbc:mysql://localhost:3306/elearning_db
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     ```

3. **Build and Run**  
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access the Application**  
   Open your browser and navigate to:  
   ```
   http://localhost:8080
   ```

---

## 🧪 Default Admin Credentials  
- **Username**: `admin`  
- **Password**: `admin123` *(Update after login for security)*  

---

## 📚 Pages & Functionality  
| Page          | Description                          | Roles Allowed          |
|---------------|--------------------------------------|------------------------|
| `/courses`    | Manage courses (add/edit/delete)     | ADMIN, INSTRUCTOR      |
| `/lesson`     | Manage lessons                       | ADMIN, INSTRUCTOR      |
| `/materials`  | Upload and view study materials      | ADMIN, INSTRUCTOR      |
| `/enrollments`| Track user enrollments               | USER, ADMIN            |
| `/profile`    | Update user profile                  | All Users              |
| `/users/list` | Manage users (ADMIN only)            | ADMIN                  |

---

## 🛡️ Security Features  
- Role-based access control via Spring Security.  
- CSRF protection in all forms.  
- Encrypted password storage using `BCryptPasswordEncoder`.  

---

## 📦 Project Structure  
```
src/main/
├── java/com.elearning/
│   ├── Controller/     → Handles HTTP requests
│   ├── Entity/         → Database models (Course, User, etc.)
│   ├── Repository/     → JPA repositories
│   ├── Service/        → Business logic
│   └── Security/       → Security configuration
└── resources/
    ├── templates/      → Thymeleaf HTML templates
    └── application.properties → App configuration
```

---

