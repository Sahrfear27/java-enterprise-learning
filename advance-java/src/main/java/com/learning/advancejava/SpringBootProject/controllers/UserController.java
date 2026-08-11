package com.learning.advancejava.SpringBootProject.controllers;

/*
Client / Postman
      ↓
 UserController
      ↓
UserDetailsRequestModel
      ↓
    UserDTO
      ↓
    UserService
      ↓
  UserServiceImpl
      ↓
    UserEntity
      ↓
    UsersRepository
      ↓
PostgreSQL

/**
 * Entry point for HTTP requests related to users.
 *
 * FLOW:
 * Client/Postman
 *      ↓
 * UserController
 *      ↓
 * UserService
 *
 * Responsibilities:
 * 1. Receive HTTP requests.
 * 2. Validate incoming request data.
 * 3. Convert Request Model -> UserDTO.
 * 4. Call UserService.
 * 5. Convert returned UserDTO -> UserResponse.
 * 6. Send HTTP response back to the client.
 *
 * The controller should NOT directly communicate with:
 * - UsersRepository
 * - UserEntity
 * - PostgreSQL


 Note: The controller talks to the Service Layer
 */


import com.learning.advancejava.SpringBootProject.model.request.UserDetailsRequestModel;
import com.learning.advancejava.SpringBootProject.model.request.UserUpdateRequestModel;
import com.learning.advancejava.SpringBootProject.model.response.UserResponse;
import com.learning.advancejava.SpringBootProject.services.UserService;
import com.learning.advancejava.SpringBootProject.shared.UserDTO;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final ModelMapper modelMapper;
    public UserController(UserService userService, ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }
    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody UserDetailsRequestModel request) {

        // Convert incoming HTTP request object into a DTO.
        UserDTO userDTO = modelMapper.map(request, UserDTO.class);

        // Send the DTO to the service layer.
        UserDTO createdUser =
                userService.createUser(userDTO);

        // Convert returned DTO into an API response object.
        UserResponse response =
                modelMapper.map(createdUser, UserResponse.class);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(@RequestParam (defaultValue = "0") int page, @RequestParam(defaultValue = "10") int limit){
        List<UserDTO> users = userService.getUsers(page, limit);

        //Convert each user DTO into a user response
        List<UserResponse> responses = users.stream().map(userDTO -> modelMapper.map(userDTO, UserResponse.class)).toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/by-email")
    public ResponseEntity<UserResponse> getUser(
            @RequestParam String email) {

        UserDTO user = userService.getUser(email);

        UserResponse response =
                modelMapper.map(user, UserResponse.class);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable String userId,
            @Valid @RequestBody UserUpdateRequestModel request) {

        // Convert the incoming request into a DTO.
        UserDTO updatedUserDTO =
                modelMapper.map(request, UserDTO.class);

        // Send the userId and update information to the service.
        UserDTO updatedUser =
                userService.updateUser(userId, updatedUserDTO);

        // Convert the returned DTO into a response object.
        UserResponse response =
                modelMapper.map(updatedUser, UserResponse.class);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable String userId) {

        userService.deleteUser(userId);

        // 204 means the operation succeeded and no body is returned.
        return ResponseEntity.noContent().build();
    }
}
