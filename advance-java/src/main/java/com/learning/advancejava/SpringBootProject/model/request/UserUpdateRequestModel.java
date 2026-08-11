package com.learning.advancejava.SpringBootProject.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents the JSON body used to update an existing user.
 *
 * FLOW:
 * Client/Postman
 *      ↓
 * PUT /users/{userId}
 *      ↓
 * UserUpdateRequestModel
 *      ↓
 * UserController
 *      ↓
 * UserDTO
 *      ↓
 * UserServiceImpl
 *
 * Password changes are intentionally excluded for now.
 */
@Getter
@Setter
@NoArgsConstructor
public class UserUpdateRequestModel {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
}