package com.learning.advancejava.TestDrivenDevelopment.service;

import com.learning.advancejava.TestDrivenDevelopment.model.User;

public interface UserService {
    User createUser(String firstname, String lastname, String email, String password, String repeatPassword);
}
