package com.learning.advancejava.TestDrivenDevelopment.service;

public class EmailNotificationServiceException extends RuntimeException{
    public EmailNotificationServiceException(String message) {
        super(message);
    }
}
