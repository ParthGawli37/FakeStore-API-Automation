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
Assert.assertEquals(response.getStatusCode(), 200);
```

### Response Body Validation

```java
Assert.assertNotNull(response.jsonPath().get("id"));
```

### Response Time Validation

```java
Assert.assertTrue(response.getTime() < 5000);
```

### CRUD Validation

- Create Resource
- Read Resource
- Update Resource
- Delete Resource

### Negative Scenarios

Ids that do not exist (`999999`) or are not numbers (`abc`). FakeStore answers these in different ways, so the tests
accept more than one status code.

---

# 🚀 Execution

You need a JDK (17 or newer), [Maven](https://maven.apache.org/install.html) and an internet connection.

```bash
git clone https://github.com/ParthGawli37/FakeStore-API-Automation.git
cd FakeStore-API-Automation
mvn clean test
```

This runs all 21 tests. The report is `target/surefire-reports/index.html`.

In Eclipse, right-click `testng.xml` and choose **Run As > TestNG Suite** to run the same tests.

FakeStore only pretends to save changes, so the tests don't alter anything.

---

# 📊 API Coverage Summary

| Module | Coverage |
|----------|----------|
| Products | CRUD + Negative |
| Users | CRUD + Negative |
| Carts | CRUD + Negative |

### Total Test Classes

18, with 21 tests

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
