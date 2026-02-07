# Shopping_API
* This is task assigned for evaluation of Java Developer opportunity.

# Product Service – Spring Boot REST API

This project is a simple **Spring Boot RESTful API** demonstrating clean architecture, validation, and proper response handling. It provides APIs to **add a product** and **fetch a product by ID**, using an **H2 in-memory database**.

The project follows a **layered architecture**, clean coding practices, and includes **Postman documentation** for easy API testing.

---

## 🚀 Features

* RESTful APIs using Spring Boot
* Layered architecture (Controller, Service, Repository, Entity, DTO)
* H2 in-memory database
* Auto-generated Product ID
* Request validation
* Consistent API response using `ProductResponse`
* Clean and readable code structure
* Postman collection for API testing

---

## 🧱 Tech Stack

* Java 8+
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Lombok
* Maven

---

## 📁 Project Architecture

```
controller  →  Handles HTTP requests & responses
service     →  Business logic
repository  →  Database interaction (JPA)
entity      →  JPA entities
DTO         →  Request & response objects
```

This layered approach ensures **separation of concerns**, better maintainability, and clean code.

## 🧾 ProductResponse Structure

All APIs return a consistent response structure using `ProductResponse`:

```java
private int statusCode;
private String message;
private Object data;
```

This ensures uniform API responses for both success and error scenarios.

---

## 🗄️ Database Configuration (H2)

* In-memory H2 database
* Auto table creation using JPA
* No external database setup required

H2 Console (if enabled):

```
http://localhost:8080/h2-console
```

---

## ▶️ How to Run the Project Locally

1. Clone the repository:

```bash
git clone https://github.com/sidheshwarMarepalle7/Shopping_API.git
```

2. Navigate to the project directory:

```bash
cd product-service
```

3. Build and run the application:

```bash
mvn spring-boot:run
```

4. Application will start at:

```
http://localhost:8081/products
```

---

## 🧪 Postman Documentation

* A Postman collection is provided in the repository
* Import the collection into Postman to test all APIs
* Includes sample requests and responses

---

## 🔍 How to Review This Project from GitHub

1. **Clone the repository** from GitHub
2. **Review the package structure** to understand the layered architecture
3. Check the **Controller layer** for API definitions
4. Review the **Service layer** for business logic
5. Inspect the **Repository layer** for database interaction
6. Verify **DTOs and response structure** for clean API design
7. Run the project locally and test APIs using the provided Postman collection

---

## 🎯 Key Highlights

* Clean and maintainable code
* Industry-standard REST API practices
* Easy to extend (can switch H2 → MySQL/PostgreSQL)
* Ideal for learning, interviews, and demos

---

## 👨‍💻 Author

Developed as a learning-focused Spring Boot REST API project following clean architecture principles.

---

✅ *Feel free to clone, review, and test the project. Suggestions and improvements are welcome!*

