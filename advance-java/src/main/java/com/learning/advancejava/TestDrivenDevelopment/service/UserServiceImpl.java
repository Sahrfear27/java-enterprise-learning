package com.learning.advancejava.TestDrivenDevelopment.service;

import com.learning.advancejava.TestDrivenDevelopment.dao.UserRepository;
import com.learning.advancejava.TestDrivenDevelopment.dao.UserRepositoryImpl;
import com.learning.advancejava.TestDrivenDevelopment.model.User;

import java.util.UUID;

public class UserServiceImpl implements UserService {
    UserRepository userRepository;
    EmailVerificationService emailVerificationService;

    public UserServiceImpl(UserRepository userRepository, EmailVerificationService emailVerificationService) {
        this.userRepository = userRepository;
        this.emailVerificationService = emailVerificationService;
    }

    @Override
    public User createUser(
            String firstname,
            String lastname,
            String email,
            String password,
            String repeatPassword
    ) {
        if(firstname == null || firstname.trim().isEmpty()){
            throw new IllegalArgumentException("Use's first name is empty");
        }

        if(lastname == null || lastname.trim().isEmpty()){
            throw new IllegalArgumentException("Use's first name is empty");
        }
        User user = new User(firstname, lastname, email, UUID.randomUUID().toString());

        boolean isUserCreated ;
        try{
            isUserCreated = userRepository.save(user);
        }catch (RuntimeException ex){
            throw new UserServiceException(ex.getMessage());
        }

        if(!isUserCreated) throw new UserServiceException("Could not create user");
       try{
           emailVerificationService.scheduleEmailConfirmation(user);
       }catch (RuntimeException ex){
           throw new UserServiceException(ex.getMessage());
       }
        return user;
    }
    public void demo(){

    }
}
