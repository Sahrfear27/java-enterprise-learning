package com.learning.advancejava.users;

import com.learning.advancejava.TestDrivenDevelopment.dao.UserRepository;
import com.learning.advancejava.TestDrivenDevelopment.model.User;
import com.learning.advancejava.TestDrivenDevelopment.service.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @InjectMocks //This will create a new instance of userService and inject an object of userRepository
    UserServiceImpl userService;
    @Mock //Mockito will automatically create a mock object that implement the userRepositoryObject
    UserRepository userRepository;

    @Mock
    EmailVerificationServiceImpl emailVerificationService;
    String firstname;
    String lastname;
    String email;
    String password;
    String repeatPassword;
    @BeforeEach
    void init(){
//         userService = new UserServiceImpl();

         firstname = "Sahrfear";
         lastname = "McCarthy";
         email = "sahrfear@gmail.com";
         password = "12345";
         repeatPassword = "12345";
    }
    @DisplayName("Create User Details Object")
    @Test
    void createUser_WhenUserDetailsAreProvided(){
//        //Arrange
//        UserService userService = new UserServiceImpl();
//        String firstname = "Sahrfear";
//        String lastname = "McCarthy";
//        String email = "sahrfear@gmail.com";
//        String password = "12345";
//        String repeatPassword = "12345";

        //Tell Mockito to use any value of user class
//        Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(true);
        Mockito.when(userRepository.save(any(User.class))).thenReturn(true);
        //Act
      User user =   userService.createUser(firstname, lastname, email,password, repeatPassword);

        //Assert
        assertNotNull(user, "The CreateUser Cannot be null");
        assertEquals(firstname, user.getFirstName(), "First name is incorrect");
        assertEquals(lastname, user.getLastname(), "Last name is incorrect");
        assertEquals(email, user.getEmail(), "Email incorrect");
        assertNotNull(user.getUserId());

//        Mockito.verify(userRepository, Mockito.times(2)).save((Mockito.any(User.class)));
        Mockito.verify(userRepository, Mockito.times(1)).save((any(User.class)));

    }

    @DisplayName("Empty first name should cause exception")
    @Test
    void createUser_WhenFirstNameIsEmpty_ShouldThrowException(){
        //Arrange
//        UserService userService = new UserServiceImpl();
         firstname = "";
        String expectedMessage = "Use's first name is empty";

        //Act
        IllegalArgumentException ex= Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.createUser(firstname, lastname, email,password,repeatPassword);
        }, "Empty first name should've cause an illegal argument exception");


        //Assert
        assertEquals(expectedMessage, ex.getMessage());
    }

    @Test
    void ShouldThrowException_whenSaveMethodfail(){
        //Arrange
        when(userRepository.save(any(User.class))).thenThrow(RuntimeException.class);

        //Act
        assertThrows(UserServiceException.class,()->{
            userService.createUser(firstname, lastname, email, password, repeatPassword);
        }, "Should have thrown UserServiceException instead");
        //Assert
    }

    @Test
    void ShouldThrowError_WhenEmailNotificationExceptionIsThrown(){
        //Arrange
        when(userRepository.save(any(User.class))).thenReturn(true);
//        when(emailVerificationService.scheduleEmailConfirmation(any(User.class))).thenThrow();

        doThrow(EmailNotificationServiceException.class)
                .when(emailVerificationService)
                .scheduleEmailConfirmation(any(User.class));

//        doNothing().when(emailVerificationService).scheduleEmailConfirmation(any(User.class));

        //Act and Assert
        assertThrows(UserServiceException.class,()->{
            userService.createUser(firstname, lastname, email, password, repeatPassword);
        }, "Should have thrown UserServiceException instead");

        verify(emailVerificationService, times(1)).scheduleEmailConfirmation(any(User.class));
    }

    //How mokito should call a real object
    @DisplayName("Shedule email confirmation is executed")
    @Test
    void testCreateUser_WhenUserCreated_scheduledEmailConfirmation(){
        //Arrange
        when(userRepository.save(any(User.class))).thenReturn(true);

        doCallRealMethod().when(emailVerificationService).scheduleEmailConfirmation(any(User.class));

        //Act
        userService.createUser(firstname, lastname, email, password, repeatPassword);
        verify(emailVerificationService, times(1)).scheduleEmailConfirmation(any(User.class));
    }
}
