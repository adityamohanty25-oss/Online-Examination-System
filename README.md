# Online Examination System

A web-based Online Examination System built using Java, Spring Boot, Spring Security, Thymeleaf, and MySQL.

## Features

- User registration and login
- Secure password hashing
- Multiple-choice examinations
- Automatic result calculation
- Exam result history
- MySQL database integration

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Thymeleaf
- MySQL
- Maven

## Prerequisites

- Java 17 or compatible JDK
- Maven
- MySQL Server

## Setup and Run

1. Clone this repository.
2. Create or configure the MySQL database.
3. Set your database credentials using the `DB_USERNAME` and `DB_PASSWORD` environment variables.
4. Run the application:

   ```bash
   mvn spring-boot:run
   ```

5. Open `http://localhost:8081` in your browser.

## Configuration

Update `src/main/resources/application.properties` if your database settings differ. Never commit real database passwords or other secrets to GitHub.
