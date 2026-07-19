package com.learning.advancejava.TestDrivenDevelopment.model;

import lombok.Getter;

@Getter
public class User {
    private final String firstName;
    private final String lastname;
    private final String email;
    private final String userId;

    public User(String firstName, String lastname, String email, String userId) {
        this.firstName = firstName;
        this.lastname = lastname;
        this.email = email;
        this.userId = userId;
    }
}
