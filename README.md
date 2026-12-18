<<<<<<< HEAD
# Online Examination System

A full-stack online MCQ examination app built with Java 17, Spring Boot, Spring Security, Thymeleaf, Spring Data JPA, and MySQL.

## Features
- Registration and login
- Passwords stored using BCrypt hashing
- Login-protected dashboard
- Multiple-choice questions with four options
- Submit exam and instantly calculate score/percentage
- Review selected and correct answers
- Saves each attempt to MySQL and shows result history
- Responsive UI

## Requirements
- JDK 17 or later
- Maven 3.9+ (or use an IDE with Maven support)
- MySQL Server 8.0+ and a MySQL user/password

## Setup
1. Extract the ZIP.
2. Start MySQL Server.
3. Open `src/main/resources/application.properties`.
4. Change `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials. Replace `YOUR_MYSQL_PASSWORD`.
5. From the project folder run:
   ```bash
   mvn spring-boot:run
   ```
   Or import the folder as an existing Maven project in Eclipse/IntelliJ and run `OnlineExamApplication.java`.
6. Open `http://localhost:8080`.
7. Choose **Create an account**, register, then log in and start the exam.

The app creates the `online_exam` database (if the MySQL account has permission) and tables automatically. It seeds 10 sample questions on the first run.

## Troubleshooting
- **Access denied for user**: check the MySQL username/password in `application.properties`.
- **Communications link failure**: confirm MySQL Server is running and listening on port 3306.
- **Port 8080 already in use**: change `server.port=8080` to `server.port=8081`, then visit port 8081.
- **Maven not recognized**: install Maven or run via the Maven wrapper provided by your IDE.
- **Whitelabel 404**: start the application and open `/` or `http://localhost:8080/login`, not a template file directly.

## Database tables
- `users`: registered account and BCrypt password hash
- `question`: question, four options, correct option
- `exam_result`: username, score, total questions, submitted timestamp

## Important
This is a learning/demo project. For a production exam platform, add email verification, password reset, admin question management, exam timers, stronger auditing, and appropriate deployment/security configuration.
=======
# Online-Examination-System
Java Spring Boot and MySQL based Online Examination System
>>>>>>> b8cd4d7501f2b3116262bf4a344b12efd0dcb2fa
