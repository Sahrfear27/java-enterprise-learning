package com.learning.advancejava.SpringBootProject.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Thrown when a requested user does not exist.
 *
 * Spring converts this exception into HTTP 404 Not Found.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class UserServiceException extends RuntimeException {

    public UserServiceException(String message) {
        super(message);
    }
}