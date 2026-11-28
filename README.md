# Student CRUD with Spring Security

Spring Boot REST API with Student CRUD operations protected by Spring Security HTTP Basic authentication.

## Run in IntelliJ
1. Extract this ZIP.
2. IntelliJ IDEA -> File -> Open -> select the `StudentCRUDSpringSecurity` folder containing `pom.xml`.
3. Set Project SDK and language level to Java 21.
4. Wait for Maven dependencies to download (or click Reload All Maven Projects).
5. Run `StudentCrudApplication.java`. Server: `http://localhost:8080`.

## Security login
All `/api/students` endpoints require HTTP Basic authentication.
- Username: `admin`
- Password: `admin123`

In Postman choose Authorization -> Basic Auth and enter these credentials.

## CRUD endpoints
| Method | URL | Operation |
|---|---|---|
| POST | `/api/students` | Add student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

Base URL: `http://localhost:8080`

## Example POST/PUT JSON
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "department": "Computer Science",
  "age": 20
}
```

## H2 console
Open `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:studentdb`
- Username: `sa`
- Password: leave blank

The H2 console is open for local demo convenience; Student API endpoints remain protected.

## Project structure
```text
src/main/java/com/example/studentcrud/
  StudentCrudApplication.java
  config/SecurityConfig.java
  controller/StudentController.java
  entity/Student.java
  repository/StudentRepository.java
  service/StudentService.java
```

## Upload to GitHub
Create an empty repository, then run from the folder containing pom.xml:
```bash
git init
git add .
git commit -m "Student CRUD with Spring Security"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the URL with your repository URL.

Assessment demo uses an in-memory account and H2 database; student records reset when the application restarts. Change credentials and use persistent storage before production deployment.
