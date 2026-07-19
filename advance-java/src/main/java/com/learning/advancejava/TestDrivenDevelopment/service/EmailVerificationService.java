package com.learning.advancejava.TestDrivenDevelopment.service;

import com.learning.advancejava.TestDrivenDevelopment.model.User;

public interface EmailVerificationService {
    void scheduleEmailConfirmation(User user);
}
