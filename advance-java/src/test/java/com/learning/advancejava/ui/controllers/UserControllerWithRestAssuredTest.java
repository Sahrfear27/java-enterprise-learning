package com.learning.advancejava.ui.controllers;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

/**
 * Integration tests for UserController using Rest Assured.
 *
 * FLOW:
 * Rest Assured
 *      ↓
 * HTTP Request
 *      ↓
 * Spring Boot Application
 *      ↓
 * UserController
 *      ↓
 * UserService
 *      ↓
 * UsersRepository
 *      ↓
 * PostgreSQL
 *
 * Unlike @WebMvcTest, this starts the full Spring Boot application
 * and tests the complete request/response lifecycle.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ActiveProfiles("test")
class UserControllerWithRestAssuredTest {

    /**
     * Injects the random port assigned by Spring Boot.
     */
    @LocalServerPort
    private int port;

    /**
     * Runs once before all tests.
     */
    @BeforeAll
    void setUp() {
        RestAssured.baseURI = "http://localhost";
    }

    /**
     * Runs once after all tests.
     */
    @AfterAll
    void tearDown() {
        RestAssured.reset();
    }

    /**
     * Verifies that POST /users successfully creates a user.
     */
    @Order(1)
    @Test
    @DisplayName("POST /users should create and return a user")
    void testCreateUser_whenValidDetailsProvided_returnsCreatedUser() {

        // --------------------------------------------------
        // Arrange
        // --------------------------------------------------

        // Generate a unique email to avoid duplicate records.
        String uniqueEmail =
                "sahrfear." + System.currentTimeMillis() + "@gmail.com";

        // JSON request body sent to the API.
        String requestBody = """
                {
                    "firstName":"Sahrfear",
                    "lastName":"Macarthy",
                    "email":"%s",
                    "password":"Password123!",
                    "repeatedPassword":"Password123!"
                }
                """.formatted(uniqueEmail);

        // --------------------------------------------------
        // Act & Assert
        // --------------------------------------------------

        given()

                /*
                 * ==============================
                 * REST Assured Request Logging
                 * ==============================
                 *
                 * Uncomment only the logging you need.
                 */

                // Log everything about the request.
                //.log().all()

                // Log only the request headers.
                //.log().headers()

                // Log only the request body.
                //.log().body()

                // Log only the request URI.
                .log().uri()

                // Log only the HTTP method.
                //.log().method()

                // Log query/form/path parameters.
                //.log().params()

                // Log request only if validation fails.
                //.log().ifValidationFails()

                .port(port)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(requestBody)

                .when()

                // Send HTTP POST request.
                .post("/users")

                .then()

                /*
                 * ===============================
                 * REST Assured Response Logging
                 * ===============================
                 *
                 * Uncomment only the logging you need.
                 */

                // Log everything in the response.
                .log().all()

                // Log only response headers.
                .log().headers()

                // Log only response body.
                .log().body()

                // Log only cookies.
//                .log().cookies()

                // Log only if validation fails.
                .log().ifValidationFails()

                // Verify HTTP status.
                .statusCode(201)

                // Verify response content type.
                .contentType(ContentType.JSON)

                // Verify response body.
                .body("userId", notNullValue())
                .body("firstName", equalTo("Sahrfear"))
                .body("lastName", equalTo("Macarthy"))
                .body("email", equalTo(uniqueEmail));
    }
}