package com.learning.advancejava.SpringBootProject.services;

import com.learning.advancejava.SpringBootProject.shared.UserDTO;

import java.util.List;

/*
Perform CRUD Operations
* */
public interface UserService {
    UserDTO createUser(UserDTO newUser);
    List<UserDTO> getUsers(int page, int limit);
    UserDTO getUser(String email);
    UserDTO updateUser(String userId,UserDTO updatedUser);
    void deleteUser(String userId);
}
