# Spring Boot REST API with Hibernate / JPA

## RabTech Internship – Task 04

A RESTful API application developed using Spring Boot, Spring Data JPA, Hibernate, and MySQL. This project demonstrates CRUD operations, database persistence, entity relationships, custom JPQL queries, and input validation.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Validation
- Postman

## Project Structure

```text
springboot-jpa-api
├── src
│   ├── main
│   │   ├── java/com/rabtech/springbootjpaapi
│   │   │   ├── controller
│   │   │   ├── entity
│   │   │   ├── repository
│   │   │   ├── service
│   │   │   └── SpringbootJpaApiApplication.java
│   │   └── resources
│   │       └── application.properties
│   └── test
├── pom.xml
└── README.md
```

## Features

### 1. Student Management
- Create a student.
- Retrieve all students.
- Retrieve a student by ID.
- Update student details.
- Delete a student.
- Search students by name using a custom JPQL query.

### 2. Department Management
- Create a department.
- Retrieve all departments.
- Retrieve a department by ID.
- Delete a department.

### 3. JPA Relationships
- One-to-Many relationship between Department and Student.
- Many-to-One relationship between Student and Department.

### 4. Input Validation
- `@NotNull`
- `@Size`
- `@Email`
- `@Valid`

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE rabtech_db;
```

Configure your database credentials using environment variables.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/rabtech_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set your MySQL password in the `DB_PASSWORD` environment variable before running the application.

## API Endpoints

### Student APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |
| GET | `/api/students/search?name=Deepika` | Search by name |

### Department APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| POST | `/api/departments` | Create department |
| DELETE | `/api/departments/{id}` | Delete department |

## Running the Application

1. Clone the repository.

```bash
git clone https://github.com/deepika-codes12/springboot-jpa-api.git
```

2. Navigate to the project directory.

```bash
cd springboot-jpa-api
```

3. Set the MySQL password environment variable in PowerShell.

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

4. Run the application.

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## Testing

The APIs were tested using Postman.

- Student CRUD operations.
- Department creation and retrieval.
- Student-Department relationship.
- Custom JPQL search query.
- Input validation with invalid data.

## Build Verification

```powershell
.\mvnw.cmd install
```

**Build Status:** SUCCESS

## Author

Deepika

**Internship:** RabTech  
**Task:** Task 04 – Spring Boot REST API & Hibernate / JPA Persistence
