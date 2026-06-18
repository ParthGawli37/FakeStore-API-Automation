# 🚀 FakeStore API Automation Framework

<div align="center">

### REST API Automation Testing Project

Java • Rest Assured • TestNG • Maven

</div>

---

# 📌 Project Overview

This project is an API Automation Testing Framework developed using Java, Rest Assured, TestNG, and Maven.

The framework validates CRUD operations, response data, status codes, response times, and negative scenarios for the FakeStore REST API.

The project demonstrates practical API automation skills commonly used by QA Engineers, Automation Test Engineers, and SDETs.

---

# 🎯 Project Objectives

- Validate REST API endpoints
- Perform CRUD operation testing
- Verify HTTP response codes
- Validate API response payloads
- Test negative scenarios
- Execute automated API regression tests
- Generate execution reports
- Maintain automation using Maven and GitHub

---

# 🌐 API Under Test

### FakeStore API

https://fakestoreapi.com

---

# 🏗 Test Coverage

## Products API

| Test Case |
|------------|
| Get All Products |
| Get Single Product |
| Create Product |
| Update Product |
| Delete Product |
| Negative Scenarios |

---

## Users API

| Test Case |
|------------|
| Get All Users |
| Get Single User |
| Create User |
| Update User |
| Delete User |
| Negative Scenarios |

---

## Carts API

| Test Case |
|------------|
| Get All Carts |
| Get Single Cart |
| Create Cart |
| Update Cart |
| Delete Cart |
| Negative Scenarios |

---

# 📂 Project Structure

```text
FakeStore-API-Automation
│
├── src
│   │
│   ├── test
│   │   └── java
│   │
│   │       ├── base
│   │       │   └── BaseTest.java
│   │       │
│   │       ├── carts
│   │       │   ├── GetAllCartsTest.java
│   │       │   ├── GetSingleCartTest.java
│   │       │   ├── CreateCartTest.java
│   │       │   ├── UpdateCartTest.java
│   │       │   ├── DeleteCartTest.java
│   │       │   └── CartNegativeTests.java
│   │       │
│   │       ├── products
│   │       │   ├── GetAllProductsTest.java
│   │       │   ├── GetSingleProductTest.java
│   │       │   ├── CreateProductTest.java
│   │       │   ├── UpdateProductTest.java
│   │       │   ├── DeleteProductTest.java
│   │       │   └── ProductNegativeTests.java
│   │       │
│   │       └── users
│   │           ├── GetAllUsersTest.java
│   │           ├── GetSingleUserTest.java
│   │           ├── CreateUserTest.java
│   │           ├── UpdateUserTest.java
│   │           ├── DeleteUserTest.java
│   │           └── UserNegativeTests.java
│
├── testng.xml
├── pom.xml
└── README.md
```

---

# 🛠 Technology Stack

| Category | Technology |
|-----------|------------|
| Language | Java |
| API Automation | Rest Assured |
| Framework | TestNG |
| Build Tool | Maven |
| IDE | Eclipse |
| Version Control | GitHub |

---

# ✅ API Validations Performed

### Status Code Validation

```java
response.then().statusCode(200);
```

### Response Body Validation

```java
body("id", equalTo(1));
```

### Response Time Validation

```java
response.time();
```

### Header Validation

```java
response.getHeader("Content-Type");
```

### CRUD Validation

- Create Resource
- Read Resource
- Update Resource
- Delete Resource

---

# 🚀 Execution

## Run Complete API Suite

```bash
mvn clean test
```

## Run Through TestNG

```bash
mvn test
```

---

# 📊 API Coverage Summary

| Module | Coverage |
|----------|----------|
| Products | CRUD + Negative |
| Users | CRUD + Negative |
| Carts | CRUD + Negative |

### Total Test Classes

18+

### API Modules Covered

3

### Testing Types

- Functional Testing
- API Regression Testing
- Negative Testing
- CRUD Validation

---

# 🎓 Concepts Demonstrated

- REST API Testing
- HTTP Methods
- CRUD Operations
- Status Code Validation
- Response Validation
- TestNG Framework
- Maven Build Management
- API Automation Best Practices

---

# 👨‍💻 Author

## Parth Gawli

QA Automation Engineer

Skills Demonstrated:

- API Testing
- Rest Assured
- Java
- TestNG
- Maven
- GitHub
- Automation Framework Design

---

# ⭐ About This Project

This repository demonstrates a practical REST API Automation Framework built using Java, Rest Assured, and TestNG for validating real-world API workflows and CRUD operations.
