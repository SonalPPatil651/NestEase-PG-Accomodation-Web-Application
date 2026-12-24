NestEase – Backend

1\. Overview

The NestEase backend is responsible for handling the business logic, database operations, authentication, authorization and REST API communication for the NestEase PG Accommodation Discovery and Management Platform.



The backend will be developed using Java and Spring Boot following a Modular Monolith Architecture.



2\. Technology Stack

Component	Technology

Programming Language	Java 21

Framework	Spring Boot 3.x

Build Tool	Maven

Database	MySQL 8.x

ORM	Hibernate

Persistence	Spring Data JPA

Security	Spring Security

Authentication	JWT

API Architecture	REST APIs

Payment Gateway	Razorpay

Testing	JUnit 5, Mockito, Postman

3\. Architecture

The backend follows a Modular Monolith Architecture.



One Spring Boot application.



One Maven project.



One MySQL database.



One deployable JAR.



Multiple feature-based modules.



Microservices, Eureka Server, API Gateway and OpenFeign are excluded from the initial release.



4\. Backend Modules

The backend will contain the following functional modules:



Auth – Registration, login and JWT authentication.



User – User profiles, roles and account management.



Property – PG listings, rooms, amenities and image management.



Booking – Booking requests, availability and booking lifecycle.



Payment – Payment orders, verification and payment history.



Review – PG reviews and moderation.



Complaint – Complaint creation and resolution.



Common – Shared DTOs, enums and utilities.



Security – JWT processing and authorization.



Exception – Centralized exception handling.



5\. Database

Database: nestease\_db



Database technology: MySQL 8.x



The initial domain model consists of eight core entities:



User



PG



Room



Booking



Payment



Review



Complaint



Amenity



6\. API Convention

Base URL:



http://localhost:8080/api/v1



Communication format: JSON



Authentication:



Authorization: Bearer <JWT>



All controllers will expose REST endpoints and use DTOs for request and response handling.



7\. Development Guidelines

Follow feature-based package organization.



Keep controllers, services and repositories separate.



Never expose JPA entities directly through APIs.



Apply validation to incoming requests.



Enforce role-based and ownership-based authorization.



Use environment variables for sensitive configuration.



Write unit and integration tests.



Maintain API documentation and the shared Postman collection.



8\. Local Setup

Prerequisites:



JDK 21



Maven Wrapper



MySQL 8.x



Git



Postman



Build and test:



mvnw.cmd clean test



Run the backend:



mvnw.cmd spring-boot:run



9\. Project Status

Current status: Initial project structure created.



Spring Boot application initialization: Pending.



Database configuration: Pending.



API development: Pending.



Authentication and authorization: Pending.



Payment integration: Pending.



NestEase Backend | Version 1.0

