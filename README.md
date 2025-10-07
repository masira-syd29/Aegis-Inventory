Aegis Inventory: Scalable Inventory Microservice
Aegis Inventory is a RESTful microservice built with Java and Spring Boot for managing a product inventory. It provides a clean, robust, and scalable solution for core inventory management operations.

This project demonstrates mastery of modern Java development practices, including REST API design, database management with Spring Data JPA, robust testing with JUnit/Mockito, and containerization with Docker.

Technologies Used
Java 17+

Spring Boot 3

Spring Web (for REST APIs)

Spring Data JPA/Hibernate (for database persistence)

PostgreSQL (as the relational database)

Maven (for dependency management)

JUnit 5 & Mockito (for unit testing)

Docker (for containerization)

Prerequisites
Before you begin, ensure you have the following installed:

JDK 17 or later

Apache Maven

Docker

A running PostgreSQL instance

Getting Started
1. Database Setup
   Make sure your PostgreSQL server is running.

Create a database for the application. For example:

CREATE DATABASE aegis_inventory_db;

Update the database connection details in src/main/resources/application.properties:

spring.datasource.url=jdbc:postgresql://localhost:5432/aegis_inventory_db
spring.datasource.username=<your_postgres_user>
spring.datasource.password=<your_postgres_password>

2. Build and Run with Maven
   You can build and run the application using the Spring Boot Maven plugin.

Clone the repository:

git clone <repository-url>
cd aegis-inventory

Run the application:

mvn spring-boot:run

The application will start on http://localhost:8080.

3. Build and Run with Docker
   You can also run the application inside a Docker container.

Build the Docker image:

docker build -t aegis-inventory .

Run the Docker container:

docker run -p 8080:8080 --name aegis-inventory-app \
-e SPRING_DATASOURCE_URL=jdbc:postgresql://<your_host_ip>:5432/aegis_inventory_db \
-e SPRING_DATASOURCE_USERNAME=<your_postgres_user> \
-e SPRING_DATASOURCE_PASSWORD=<your_postgres_password> \
aegis-inventory

Note: Replace <your_host_ip> with your machine's IP address if PostgreSQL is running on the host. On Docker for Desktop, you can often use host.docker.internal.

API Endpoints
The base URL for the API is http://localhost:8080/api/products.

Method

Endpoint

Description

Sample Body

GET

/

Get all products.

N/A

GET

/{id}

Get a single product by ID.

N/A

POST

/

Create a new product.

{"name":"Laptop","description":"A powerful laptop","quantity":10,"price":1200.00}

PUT

/{id}

Update an existing product.

{"name":"Gaming Laptop","description":"A very powerful laptop","quantity":8,"price":1550.50}

DELETE

/{id}

Delete a product by ID.

N/A

Example cURL Commands:
Get all products:

curl -X GET http://localhost:8080/api/products

Create a product:

curl -X POST -H "Content-Type: application/json" -d '{"name":"Wireless Mouse","description":"Ergonomic wireless mouse","quantity":50,"price":25.99}' http://localhost:8080/api/products

Get product by ID (e.g., ID 1):

curl -X GET http://localhost:8080/api/products/1

Update product by ID (e.g., ID 1):

curl -X PUT -H "Content-Type: application/json" -d '{"name":"Wireless Mouse Pro","description":"Ergonomic wireless mouse with extra buttons","quantity":45,"price":35.99}' http://localhost:8080/api/products/1

Delete product by ID (e.g., ID 1):

curl -X DELETE http://localhost:8080/api/products/1
