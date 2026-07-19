package com.learning.advancejava.TestDrivenDevelopment.service;

import com.learning.advancejava.TestDrivenDevelopment.model.User;

public class EmailVerificationServiceImpl implements EmailVerificationService {
    @Override
    public void scheduleEmailConfirmation(User user) {
        //Put user details into email queue
    }
}
