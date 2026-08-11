package com.learning.advancejava.SpringBootProject.io;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Represents a user stored in the database.
 * Maps the UserEntity object to the "users" table
 * and is used by the repository layer for database operations.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity implements Serializable {

    // Primary key used internally by the database.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Public user ID used by the application/API.
    @Column(nullable = false, unique = true)
    private String userId;

    // User's first name.
    @Column(nullable = false, length = 50)
    private String firstName;

    // User's last name.
    @Column(nullable = false, length = 50)
    private String lastName;

    // User's email address. Must be unique.
    @Column(nullable = false, length = 120, unique = true)
    private String email;

    // Stores the encoded/encrypted password.
    // Never store the raw password in the database.
    @Column(nullable = false)
    private String encryptedPassword;
}