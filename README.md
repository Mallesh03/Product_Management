# Product Management Console Application

## Project Overview
This is a Spring Boot console application for managing products with a clean layered architecture. The application supports full CRUD operations for products and persists data in MySQL using Spring Data JPA.

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Validation
- MySQL
- Lombok
- Maven

## Project Structure
```text
com.mallesh.productmanagement
├── cli
├── service
│   └── impl
├── repository
├── entity
├── dto
├── exception
├── mapper
└── ProductManagementApplication
```

## Setup Instructions
1. Install Java 17.
2. Install Maven.
3. Start MySQL and create the database:
```sql
CREATE DATABASE productdb;
```
4. Update the database username and password in `src/main/resources/application.properties` if needed.

## Database Setup
The application uses the following database configuration:
- URL: `jdbc:mysql://localhost:3306/productdb`
- Username: `root`
- Password: ``

Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so the `products` table is created automatically on startup.

## Run Instructions
Run the application with Maven:
```bash
mvn spring-boot:run
```

Or run the packaged jar:
```bash
mvn clean package
java -jar target/product-management-0.0.1-SNAPSHOT.jar
```

## Console Usage
When the application starts, use the menu to:
- create a product
- list all products
- get a product by ID
- update a product
- delete a product
- exit the application

## Data Model
The product record includes:
- `name`
- `price`
- `quantity`

## Notes
This application runs as a console program and does not expose HTTP endpoints or Swagger UI.
