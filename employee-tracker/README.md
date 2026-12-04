# Employee Tracker (Spring Boot + MySQL)

Fields: firstName, lastName, DOB, projectName. Features: list, search, add, edit, delete.

## Requirements
- Java 17+
- Maven 3.8+ (or use the one bundled in your IDE)
- MySQL 8+ running on localhost:3306

## Setup
1. Open `src/main/resources/application.properties` and set your MySQL `username` and `password`.
2. The database `employee_db` and the `employees` table are created automatically on first run.
   (To create the database manually: `CREATE DATABASE employee_db;`)

## Run
    mvn spring-boot:run
Then open http://localhost:8080

## Import into an IDE
- IntelliJ IDEA: File > Open > select the `pom.xml` > "Open as Project".
- Eclipse / STS: File > Import > Maven > Existing Maven Projects.
Run `EmployeeTrackerApplication`.
