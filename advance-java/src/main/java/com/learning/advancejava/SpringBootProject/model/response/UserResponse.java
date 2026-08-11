package com.learning.advancejava.SpringBootProject.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents user data returned OUT of the REST API.
 *
 * FLOW:
 * UserServiceImpl
 *      ↓
 * UserDTO
 *      ↓
 * UserController
 *      ↓
 * UserResponse
 *      ↓
 * Client/Postman
 *
 * Password information is intentionally not returned.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private String userId;
    private String firstName;
    private String lastName;
    private String email;
}