# airtel Inventory Management System

## Overview

`airtel Inventory Management System` is a Spring Boot application for managing assets, assignments, departments, employees, issue/return records, audit logs, and users. It uses Thymeleaf for server-side templates and Spring Data JPA for persistence.

## Features

- Asset list, view, create, update, and delete
- Department and employee management
- Issue and return tracking
- Audit history
- User management and login support

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL connector
- Maven

## Prerequisites

- JDK 17
- Maven
- A database (MySQL recommended)

## Run the application

From the project root directory:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
mvnw.cmd spring-boot:run
```

## Project Structure

- `src/main/java` - application source code
- `src/main/resources/templates` - Thymeleaf templates
- `src/main/resources/application.properties` - Spring Boot configuration

## Authors

- NIYOKWIZERWA Oscar
- AJENEZA Aline
