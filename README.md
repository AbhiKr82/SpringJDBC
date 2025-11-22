# Spring JDBC Student Management Application

## Overview
This is a **Spring Boot application** that demonstrates **Spring JDBC** integration for managing student records in a MySQL database. The application showcases best practices for database operations using a layered architecture pattern (Model-Service-Repository).

## Project Structure

```
springJDBC/
├── src/
│   ├── main/
│   │   ├── java/com/example/springJDBC/
│   │   │   ├── SpringJdbcApplication.java       # Main entry point
│   │   │   ├── model/
│   │   │   │   └── Student.java                 # Student entity
│   │   │   ├── service/
│   │   │   │   └── StudentService.java          # Business logic layer
│   │   │   └── repository/
│   │   │       └── StudentRepository.java       # Data access layer
│   │   └── resources/
│   │       ├── application.properties           # Configuration
│   │       ├── schema.sql                       # Database schema
│   │       └── data.sql                         # Sample data
│   └── test/
│       └── java/com/example/springJDBC/
│           └── SpringJdbcApplicationTests.java
├── pom.xml                                       # Maven configuration
└── README.md
```

## Key Components

### 1. Student Model (`model/Student.java`)
- Represents a student with properties:
  - `rollNo` (int) - Unique roll number
  - `name` (String) - Student's full name
  - `marks` (int) - Academic marks
- Spring component with **prototype scope** for creating new instances

### 2. StudentRepository (`repository/StudentRepository.java`)
- Data access layer using Spring's `JdbcTemplate`
- **Methods:**
  - `save(Student)` - Inserts a student record into the database
  - `findAll()` - Retrieves all student records with custom RowMapper

### 3. StudentService (`service/StudentService.java`)
- Business logic layer
- **Methods:**
  - `addStudent(Student)` - Delegates to repository's save method
  - `getStudents()` - Delegates to repository's findAll method

### 4. Main Application (`SpringJdbcApplication.java`)
- Entry point for the Spring Boot application
- Initializes application context and retrieves beans
- Currently demonstrates fetching and displaying all students from the database

## Technology Stack

| Technology | Version |
|-----------|---------|
| Spring Boot | 4.0.0 |
| Java | 21 |
| MySQL Connector | 9.4.0 |
| Maven | (bundled with Spring Boot) |

## Dependencies

```xml
<!-- Spring Boot JDBC Starter -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>

<!-- MySQL Driver -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.4.0</version>
</dependency>
```

## Database Configuration

### Connection Details
- **Database URL**: `jdbc:mysql://localhost:3306/StudentDatabase`
- **Username**: `root`
- **Password**: `1234567890`
- **Driver**: `com.mysql.cj.jdbc.Driver`

### Database Schema
```sql
CREATE TABLE student (
    rollNo INT PRIMARY KEY,
    name VARCHAR(50),
    marks INT
);
```

### Sample Data
The application comes with pre-populated sample data:
| RollNo | Name | Marks |
|--------|------|-------|
| 101 | Abhimanyu Kumar | 67 |
| 102 | Rohit Kumar | 79 |
| 103 | Ishank Kumar | 89 |

## Getting Started

### Prerequisites
- Java 21 or higher
- MySQL Server running locally
- Maven (or use the bundled `mvnw`)

### Setup Steps

1. **Create the Database**
   ```sql
   CREATE DATABASE StudentDatabase;
   ```

2. **Update Database Credentials** (if needed)
   - Edit `src/main/resources/application.properties`
   - Update `spring.datasource.username` and `spring.datasource.password`

3. **Build the Application**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   or
   ```bash
   ./mvnw spring-boot:run
   ```

### Expected Output
```
RollNo      StudentName          marks
101         Abhimanyu Kumar      67
102         Rohit Kumar          79
103         Ishank Kumar         89
```




## Features

 **Spring JDBC Integration** - Using JdbcTemplate for database operations  
 **Layered Architecture** - Clear separation of concerns (Model-Service-Repository)  
 **Dependency Injection** - Spring handles bean management and injection  
 **Auto-initialization** - Database schema and data auto-created on startup  
 **Custom RowMapper** - Maps SQL ResultSet to Student objects  



## Configuration Files

### application.properties
```properties
spring.application.name=springJDBC
spring.datasource.url=jdbc:mysql://localhost:3306/StudentDatabase
spring.datasource.username=root
spring.datasource.password=1234567890
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```





