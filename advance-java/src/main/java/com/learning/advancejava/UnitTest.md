# Test-Driven Development (TDD) Notes

---

# What is Unit Testing?

A **Unit Test** verifies the behavior of the **smallest testable unit** of an application, usually a single:

- Method
- Function
- Class

The goal is to ensure that each unit behaves correctly in isolation.

Example:

```java
public int add(int a, int b){
    return a + b;
}
```

A unit test verifies that this method returns the expected result for different inputs.

---

# Why Unit Testing?

Unit testing helps us:

- Detect bugs early
- Improve code quality
- Refactor code safely
- Document expected behavior
- Increase confidence when making code changes

---

# What is Regression Testing?

Regression testing verifies that **new code changes have not broken existing functionality.**

Example:

You fix a login bug.

Regression tests ensure:

- Login still works
- Registration still works
- Password reset still works

---

# Principles of Good Unit Tests (FIRST)

A good unit test follows the **FIRST** principles.

## F - Fast

Tests should execute quickly.

Unit tests should finish in milliseconds.

---

## I - Independent

Each test should be independent.

A test should never depend on another test.

---

## R - Repeatable

Tests should produce the same result every time regardless of:

- Machine
- Environment
- Execution order

---

## S - Self-Validating

A unit test should determine whether it passes or fails automatically using assertions.

Example:

```java
assertEquals(expected, actual);
```

---

## T - Timely

Write tests before or alongside production code (TDD).

---

# Testing Pyramid

The testing pyramid recommends writing many unit tests and fewer integration and end-to-end tests.

```
          End-to-End Tests
        --------------------
        Integration Tests
    -------------------------
          Unit Tests
```

## 1. Unit Tests

- Fast
- Mock dependencies
- Test a single class or method

---

## 2. Integration Tests

Test multiple components working together.

Usually involves:

- Database
- REST APIs
- Messaging
- Spring Context

Mocks are used sparingly.

Example:

```
Controller
     ↓
Service
     ↓
Repository
     ↓
Database
```

---

## 3. End-to-End (E2E) Tests

Tests the entire application from the user's perspective.

Example:

User opens website

↓

Logs in

↓

Makes payment

↓

Receives confirmation

---

# JUnit 5 Architecture

JUnit 5 consists of three major modules.

## JUnit Platform

Provides the foundation for launching testing frameworks on the JVM.

---

## JUnit Jupiter

The programming model for writing JUnit 5 tests.

Contains:

- @Test
- @BeforeEach
- Assertions
- Parameterized Tests

---

## JUnit Vintage

Allows older JUnit 3 and JUnit 4 tests to run on the JUnit 5 platform.

---

# Arrange • Act • Assert (AAA)

Every unit test should follow three sections.

## Arrange (Given)

Prepare data and objects.

## Act (When)

Execute the method under test.

## Assert (Then)

Verify the result.

Example:

```java
// Arrange
Calculator calculator = new Calculator();

// Act
int result = calculator.add(2,3);

// Assert
assertEquals(5,result);
```

---

# JUnit Lifecycle Annotations

## @BeforeAll

Runs once before all test methods.

Used for expensive setup.

Example:

- Database connection
- Embedded server

Must be static unless using:

```java
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
```

---

## @AfterAll

Runs once after all tests.

Used for cleanup.

---

## @BeforeEach

Runs before every test.

Common use:

```java
calculator = new Calculator();
```

---

## @AfterEach

Runs after every test.

Used for cleanup.

---

# Disable Tests

```java
@Disabled("Waiting for bug fix")
```

Temporarily skips a test.

---

# Parameterized Testing

Allows one test method to run multiple times with different inputs.

---

## @ValueSource

Single column of values.

```java
@ValueSource(strings={"John","Mary","Bob"})
```

---

## @CsvSource

Comma-separated values.

```java
@CsvSource({
"2,3,5",
"5,5,10"
})
```

---

## @CsvFileSource

Reads test data from a CSV file.

```java
@CsvFileSource(resources="/users.csv")
```

Useful when there are many test cases.

---

# Repeated Tests

```java
@RepeatedTest(3)
```

Runs the same test three times.

Useful for testing random or unstable logic.

---

# Test Execution Order

Normally JUnit executes tests in any order.

To define an order:

```java
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
```

Example:

```java
@Order(1)

@Order(2)

@Order(3)
```

---

# Test Driven Development (TDD)

TDD follows the Red-Green-Refactor cycle.

## Red

Write a failing test.

---

## Green

Write the minimum amount of code needed to make the test pass.

---

## Refactor

Improve the code while keeping all tests passing.

---

## Repeat

Repeat until the feature is complete.

---

# Mockito

Mockito is a Java testing framework used to create **test doubles**.

It allows unit tests to isolate a class by replacing real dependencies.

Example:

```java
@Mock
UserRepository repository;

@InjectMocks
UserService service;
```

---

# Test Doubles

## Dummy

Object passed but never used.

---

## Fake

Simplified implementation.

Example:

An in-memory database.

---

## Stub

Returns predefined data.

---

## Mock

Verifies interactions.

Example:

```java
verify(repository).save(user);
```

---

## Spy

Wraps a real object while allowing verification or partial mocking.

---

# Mockito Stubbing

## Return Values

```java
when(repository.findById(1L))
.thenReturn(user);
```

---

## Throw Exceptions

```java
when(repository.findById(1L))
.thenThrow(new RuntimeException());
```

---

# Stubbing Void Methods

```java
doNothing()
.when(emailService)
.sendEmail(any());
```

---

## Throw Exception

```java
doThrow(new RuntimeException())
.when(emailService)
.sendEmail(any());
```

---

## Call Real Method

```java
doCallRealMethod()
.when(service)
.calculate();
```

---

# Code Coverage

## Green

Fully covered.

---

## Yellow / Orange

Partially covered.

Usually means:

- One branch executed
- Another branch not executed

---

## Red

Not covered.

---

# JaCoCo Metrics

## Instructions

Individual Java bytecode instructions executed.

---

## Branches

Coverage of:

- if
- else
- switch

---

## Complexity (Cyclomatic Complexity)

Measures how many independent execution paths exist.

Formula:

```
Complexity = Number of decision paths + 1
```

Example:

No if statements:

Complexity = 1

One if statement:

Complexity = 2

---

## Methods

Methods executed.

---

## Classes

Classes executed.

---

## Line Coverage

Lines of code executed.

---

# Spring Boot Layers

```
Controller
      ↓
Service
      ↓
Repository
      ↓
Database
```

---

## @RestController

Defines REST API endpoints.

Example:

```java
@GetMapping("/users")
```

---

## @Service

Contains business logic.

Coordinates repositories and external services.

---

## @Repository

Handles database access.

Usually communicates using Spring Data JPA.

---

# Integration Testing

Integration testing verifies multiple components working together.

Examples:

- Controller + Service + Repository
- REST API + Database
- Kafka + Service
- Service + External HTTP API

Unlike unit tests, dependencies are usually real.

---

# @SpringBootTest

Loads the complete Spring Boot application context.

It starts:

- Beans
- Configuration
- Dependency Injection
- Embedded Web Server (if configured)

Used for integration testing.

Example:

```java
@SpringBootTest
class UserIntegrationTest {

}
```

---

# Unit Test vs Integration Test

| Unit Test | Integration Test |
|------------|------------------|
| Tests one class | Tests multiple layers |
| Uses mocks | Uses real Spring beans |
| Very fast | Slower |
| No Spring Context | Loads Spring Context |
| No database | Can use database |
| No HTTP | Can test REST endpoints |

---

# Best Practices

- Write descriptive test names.
- Test one behavior per test.
- Keep tests independent.
- Use AAA (Arrange, Act, Assert).
- Mock external dependencies in unit tests.
- Use integration tests to verify components work together.
- Keep tests readable.
- Aim for meaningful code coverage rather than 100%.

# @WebMvcTest :
- Tell spring framework to test controllers only. It run faster than IT test
# AutoConfigureMockMvc
- It auto configurat

MockMVCRequest Builder

@MockBean : Create a mock object

@SpringBootTest: 

@TestPropertySource:


Integration Test to test Data Layer:
JPA Entity: This will describe information we need to store in our application data base.
eg: user database will contain the user information object. 


JPA Repository:

Test Containers: Java library that help you run Docker Containers for your application dependencies 
such as databases or web servers directly from your test code.
It helps you test your application against real systems

Rest Assured: It is s java library that is use to test REST APIs. It helps test JSON and XML responses.
It uses BDD (Behavior Driven development)
Eg:
.given()
        .body(newUser)
.when()
        .post("/users")
.then()
        .body("id", notNullValue());

Note:  Both MockMvc and REST Assured are prominent testing frameworks widely used in the Java ecosystem (especially within Spring Boot) 
to validate REST APIs and web controllers

Rest Assured allowed us to send Actual REST APIs 

When do we use which??

