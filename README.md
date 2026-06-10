# Product Management REST API

## Project Overview
This is a Spring Boot REST API for managing products with a clean layered architecture. The application supports full CRUD operations for products and persists data in MySQL using Spring Data JPA.

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Spring Validation
- MySQL
- Lombok
- Maven

## Project Structure
```text
com.mallesh.productmanagement
├── controller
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

The API runs at:
```text
http://localhost:8080
```

## API Endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get a product by ID |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

## Example Request
```json
{
  "name": "Laptop",
  "price": 69999.99,
  "quantity": 10
}
```

## Postman Testing
Import `ProductManagement.postman_collection.json` into Postman and run the requests against:
```text
http://localhost:8080/api/products
```

## Optional Console Mode
The console runner is disabled by default so the application starts as a REST API. To enable the old console menu, set:
```properties
app.console.enabled=true
```

## Data Model
The product record includes:
- `name`
- `price`
- `quantity`

## Notes
Validation is applied to incoming product requests. Invalid requests return `400 Bad Request`, and missing products return `404 Not Found`.
