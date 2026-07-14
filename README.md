# Student Management System

Spring Boot + Thymeleaf + MySQL based Student Management System with Login, Student CRUD, Attendance and Marks/Grade tracking.

## Features
- Login/Logout (session-based, password hashed with BCrypt)
- Add / Edit / Delete / View students
- Mark and view attendance per student
- Add and view marks per student (auto-calculated grade)
- Dashboard with student count

## Tech Stack
- Java 17, Spring Boot 3.3.2
- Spring Data JPA + MySQL
- Thymeleaf + plain CSS (no frontend build step needed)
- Maven

## Default Login
```
username: admin
password: admin123
```
(Created automatically the first time the app runs.)

## Setup Steps (VS Code)

1. Install these VS Code extensions:
   - "Extension Pack for Java"
   - "Spring Boot Extension Pack"

2. Make sure MySQL Server is installed and running locally.

3. Update `src/main/resources/application.properties`:
   - Set `spring.datasource.password` to your actual MySQL root password.
   - (The database `student_management_db` will be auto-created.)

4. Open this folder in VS Code.

5. Let Maven download dependencies (VS Code does this automatically when it detects `pom.xml`), or run:
   ```
   mvn clean install
   ```

6. Run the app:
   - Open `StudentManagementSystemApplication.java`
   - Click "Run" above the `main` method
   - OR run in terminal: `mvn spring-boot:run`

7. Visit: http://localhost:8080

8. Login with admin / admin123, then start adding students.

## Project Structure
```
src/main/java/com/example/sms/
 ├── config/        -> login interceptor, security/data seeding
 ├── model/         -> Student, User, Attendance, Marks entities
 ├── repository/    -> Spring Data JPA repositories
 ├── service/       -> business logic
 └── controller/    -> web controllers (routes)
src/main/resources/
 ├── templates/     -> Thymeleaf HTML pages
 └── static/css/    -> styling
```
