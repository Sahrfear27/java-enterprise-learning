package com.learning.advancejava.SpringBootProject.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents data coming INTO the application from the client.
 *
 * FLOW:
 * Client/Postman
 *      ↓
 * UserController
 *      ↓
 * UserDetailsRequestModel
 *
 * This class receives the JSON body from POST /users.
 * It does not communicate with the database.
 *
 * The controller converts this object into UserDTO
 * before sending it to the service layer.
 */
@Getter
@Setter
@NoArgsConstructor
public class UserDetailsRequestModel {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Repeated password is required")
    private String repeatedPassword;
}