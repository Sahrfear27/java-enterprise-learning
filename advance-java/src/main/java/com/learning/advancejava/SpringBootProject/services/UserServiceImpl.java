package com.learning.advancejava.SpringBootProject.services;

import com.learning.advancejava.SpringBootProject.exceptions.UserServiceException;
import com.learning.advancejava.SpringBootProject.io.UserEntity;
import com.learning.advancejava.SpringBootProject.io.UsersRepository;
import com.learning.advancejava.SpringBootProject.shared.UserDTO;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class UserServiceImpl implements UserService{
    private final UsersRepository usersRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    public UserServiceImpl(UsersRepository usersRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public  UserDTO createUser(UserDTO newUser){
        log.info("Creating user with email: {}", newUser.getEmail());
        // Convert DTO into an entity that JPA can persist.
        UserEntity userEntity = modelMapper.map(newUser, UserEntity.class);
        userEntity.setUserId(UUID.randomUUID().toString());

        //Encrypt pw before storing it
        userEntity.setEncryptedPassword(
                passwordEncoder.encode(newUser.getPassword())
        );

        // Send the entity to the repository.The repository uses JPA/Hibernate to insert it into PostgreSQL.
        UserEntity savedUser = usersRepository.save(userEntity);
        log.info(
                "User created successfully with userId: {}",
                savedUser.getUserId()
        );

        // Convert the saved Entity back into a DTO.
        return modelMapper.map(savedUser, UserDTO.class);
    }


    @Override
    public  List<UserDTO> getUsers(int page, int limit){
        log.info(
                "Fetching users - page: {}, limit: {}",
                page,
                limit
        );

        int startIndex = page * limit;
        Pageable pageable =
                PageRequest.of(page, limit);

        Page<UserEntity> userPage =
                usersRepository.findAll(pageable);
        // Convert each UserEntity into UserDTO.
        List<UserDTO> users =
                userPage.getContent()
                        .stream()
                        .map(userEntity ->
                                modelMapper.map(userEntity, UserDTO.class))
                        .toList();
        log.info(
                "Returning {} users for page: {}",
                users.size(),
                page
        );
        return users;
    }

    @Override
    public UserDTO getUser(String email) {

        log.info("Fetching user with email: {}", email);

        // Repository searches PostgreSQL by email.
        UserEntity userEntity =
                usersRepository.findByEmail(email);

        if (userEntity == null) {

            log.warn(
                    "User not found with email: {}",
                    email
            );

            return null;
        }

        log.info(
                "User found with userId: {}",
                userEntity.getUserId()
        );

        // Convert the database Entity into a DTO.
        return modelMapper.map(userEntity, UserDTO.class);
    }

    @Override
    public UserDTO updateUser(
            String userId,
            UserDTO updatedUser) {

        log.info("Updating user with userId: {}", userId);

        // Find the existing user in PostgreSQL.
        UserEntity existingUser =
                usersRepository.findByUserId(userId);

        if (existingUser == null) {
            log.warn("User not found with userId: {}", userId);

            throw new UserServiceException(
                    "User not found with userId: " + userId
            );
        }

        // Update only the fields allowed by this operation.
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setEmail(updatedUser.getEmail());

        // Save the updated entity to PostgreSQL.
        UserEntity savedUser =
                usersRepository.save(existingUser);

        log.info("User updated successfully with userId: {}", userId);

        // Convert the saved entity back into a DTO.
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public void deleteUser(String userId) {

        log.info("Deleting user with userId: {}", userId);

        // Find the user before attempting deletion.
        UserEntity existingUser =
                usersRepository.findByUserId(userId);

        if (existingUser == null) {
            log.warn("User not found with userId: {}", userId);

            throw new UserServiceException(
                    "User not found with userId: " + userId
            );
        }

        // Delete the user from PostgreSQL.
        usersRepository.delete(existingUser);

        log.info("User deleted successfully with userId: {}", userId);
    }
}
