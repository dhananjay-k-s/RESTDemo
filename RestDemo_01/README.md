# Project README

Overview
- Simple Spring Boot application exposing product REST endpoints.
- Controller: `com.hsbc.controller.ProductController`
- Service: `com.hsbc.service.ProductService` (constructor-injected into controller)
- Entity: `com.hsbc.entity.Product`

How to run
- Build: `mvn clean package`
- Run: `mvn spring-boot:run` or run the generated jar: `java -jar target/<artifact>.jar`
- Default server port: `8080` (unless overridden in `application.properties`)

REST Endpoints (existing)
- Base path: `/products`

1. GET `/products`
- Description: Retrieve all products.
- Controller method: `findAllProducts()`
- Request: GET `http://localhost:8080/products`
- Successful response: HTTP 200
- Response body: JSON array of `Product` objects
- Example curl:
    - `curl -X GET http://localhost:8080/products`

2. POST `/products`
- Description: Create a new product.
- Controller method: `saveProduct(@RequestBody Product product)`
- Request: POST `http://localhost:8080/products`
- Request body: JSON representation of a `Product`
- Successful response: HTTP 200 (controller returns plain text `"Successfully saved"`)
- Example curl:
    - `curl -X POST -H "Content-Type: application/json" -d '{"id":1,"name":"Example","price":9.99}' http://localhost:8080/products`

Notes
- The controller currently implements only:
    - find all (GET `/products`)
    - save (POST `/products`)
- The file contains comments indicating planned endpoints: find by id, update, delete — these are not yet implemented.

Product entity structure (example)
- File: `com.hsbc.entity.Product`
- Typical fields (adjust to match actual entity):
    - `Long id`
    - `String name`
    - `String description` (optional)
    - `BigDecimal price`
    - `Integer quantity` (optional)
- Example JSON:
    - `{"id":1,"name":"Product A","description":"Sample product","price":19.99,"quantity":10}`

Testing
- Use curl or Postman to exercise endpoints.
- Add unit/integration tests under `src/test/java` for controller and service.

TODO
- Implement and expose:
    - GET `/products/{id}` — find by id
    - PUT `/products/{id}` — update
    - DELETE `/products/{id}` — delete
- Return appropriate HTTP status codes (e.g., 201 Created for POST, 404 for not found).
