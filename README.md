# Campus Event Management System

**CMSC 440 — Unit 8 Final Assignment**

A full-stack Spring Boot application for managing campus events through a REST API and a Thymeleaf web interface.

## Technology Stack

Java 17, Spring Boot, Maven, Spring Data JPA, Thymeleaf, H2 (development), PostgreSQL (production), and Railway.

## Main Features

- View, add, and delete campus events through the web interface.
- REST API with CRUD operations and location-based search.
- Input validation, duplicate detection, and error handling.
- Automated testing with JUnit and MockMvc.

## Running Locally

From the project directory, run:

`.\mvnw.cmd spring-boot:run`

Open `http://localhost:8080/events/view`.

The default development profile uses an H2 in-memory database.

## Deployed Application

[Campus Event Management System](https://campuseventapi.up.railway.app/events/view)

## REST API Example

`GET https://campuseventapi.up.railway.app/api/events`

Returns the list of campus events in JSON format.


## GitHub Repository

https://github.com/edueklitos/CampusEventAPI
