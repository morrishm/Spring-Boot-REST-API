# Spring Boot REST API — Student CRUD Service

A RESTful backend service built with **Spring Boot**, **Spring Data JPA**, and **PostgreSQL** following a layered architecture (**Controller – Service – Repository**) with **DTOs**, **ModelMapper**, and **Lombok**.

## Tech Stack

- **Java:** 25
- **Framework:** Spring Boot (Web MVC, Spring Data JPA)
- **Database:** PostgreSQL (`student_db`)
- **Utilities:** Lombok, ModelMapper
- **Build Tool:** Maven

## Project Structure

```text
src/main/java/com/example/springBootApplication
├── config
│   └── MapperConfig.java
├── controller
│   └── StudentController.java
├── dto
│   └── StudentDTO.java
├── entity
│   └── Student.java
├── repository
│   └── StudentRepository.java
├── service
│   ├── StudentService.java
│   └── impl
│       └── StudentServiceImpl.java
└── Application.java
