package com.learning.advancejava.ui.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.advancejava.SpringBootProject.controllers.UserController;
import com.learning.advancejava.SpringBootProject.model.request.UserDetailsRequestModel;
import com.learning.advancejava.SpringBootProject.model.response.UserResponse;
import com.learning.advancejava.SpringBootProject.services.UserService;
import com.learning.advancejava.SpringBootProject.shared.UserDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = UserController.class,
        excludeAutoConfiguration = SecurityAutoConfiguration.class
)
class UserControllerWebLayerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Mocked because this is a controller-layer test.
     * The real service implementation and database are not loaded.
     */
    @MockitoBean
    private UserService userService;

    /**
     * Mocked because UserController receives ModelMapper
     * through constructor injection.
     */
    @MockitoBean
    private ModelMapper modelMapper;

    @Test
    @DisplayName("POST /users should create and return a user")
    void shouldCreateUserWhenEndpointIsCalled() throws Exception {

        // Arrange: request JSON received by the controller.
        UserDetailsRequestModel request = new UserDetailsRequestModel();
        request.setFirstName("Sahrfear");
        request.setLastName("Macarthy");
        request.setEmail("sahrfear@gmail.com");
        request.setPassword("abc1234");
        request.setRepeatedPassword("abc1234");

        // DTO sent from the controller to the service.
        UserDTO requestDto = new UserDTO();
        requestDto.setFirstName(request.getFirstName());
        requestDto.setLastName(request.getLastName());
        requestDto.setEmail(request.getEmail());
        requestDto.setPassword(request.getPassword());

        // DTO returned by the mocked service.
        UserDTO createdDto = new UserDTO();
        createdDto.setUserId(UUID.randomUUID().toString());
        createdDto.setFirstName(request.getFirstName());
        createdDto.setLastName(request.getLastName());
        createdDto.setEmail(request.getEmail());

        // Response object returned by the controller.
        UserResponse expectedResponse = new UserResponse(
                createdDto.getUserId(),
                createdDto.getFirstName(),
                createdDto.getLastName(),
                createdDto.getEmail()
        );

        // Request model -> DTO
        when(modelMapper.map(
                any(UserDetailsRequestModel.class),
                eq(UserDTO.class)
        )).thenReturn(requestDto);

        // Service returns the created user.
        when(userService.createUser(any(UserDTO.class)))
                .thenReturn(createdDto);

        // Created DTO -> response model
        when(modelMapper.map(
                any(UserDTO.class),
                eq(UserResponse.class)
        )).thenReturn(expectedResponse);

        // Act
        String responseBody = mockMvc.perform(
                        post("/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        UserResponse actualResponse =
                objectMapper.readValue(responseBody, UserResponse.class);

        // Assert
        assertNotNull(actualResponse.getUserId());
        assertEquals(request.getFirstName(), actualResponse.getFirstName());
        assertEquals(request.getLastName(), actualResponse.getLastName());
        assertEquals(request.getEmail(), actualResponse.getEmail());
    }


    @Test
    @DisplayName("First name should not be empty")
    void shouldNotCreateUser_WhenFirstNameIsEmpty() throws Exception {
        // Arrange: request JSON received by the controller.
        UserDetailsRequestModel request = new UserDetailsRequestModel();
        request.setFirstName("");
        request.setLastName("Macarthy");
        request.setEmail("sahrfear@gmail.com");
        request.setPassword("abc1234");
        request.setRepeatedPassword("abc1234");

        RequestBuilder requestBuilder = MockMvcRequestBuilders.post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(new ObjectMapper().writeValueAsString(request));


        //Art
        MvcResult mvcResult = mockMvc.perform(requestBuilder).andReturn();


        //Assert
        Assertions.assertEquals(HttpStatus.BAD_REQUEST.value(), mvcResult.getResponse().getStatus(), "Invalid Response");
    }
}