Student CRUD API
A REST API for creating, viewing, updating, and deleting student records.
Tech Stack
Java
Spring Boot
Spring Web
Spring Data JPA
MySQL

Run the Application
Configure your database connection in src/main/resources/application.properties.
Run the application:
./mvnw spring-boot:run

On Windows:
mvnw.cmd spring-boot:run
The API runs at http://localhost:8080.

| Method | Endpoint | Description |
| `POST` | `/students` | Create a student |
| `GET` | `/students` | Get all students |
| `GET` | `/students/{id}` | Get a student by ID |
| `PUT` | `/students/{id}` | Update a student |
| `DELETE` | `/students/{id}` | Delete a student |
