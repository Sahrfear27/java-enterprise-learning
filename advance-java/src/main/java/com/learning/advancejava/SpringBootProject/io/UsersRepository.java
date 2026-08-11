package com.learning.advancejava.SpringBootProject.io;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 * Repository responsible for database operations involving UserEntity.
 * CrudRepository automatically provides common CRUD operations such as:
 * save(), findById(), findAll(), deleteById(), and delete().
 */
public interface UsersRepository
        extends CrudRepository<UserEntity, Long>, PagingAndSortingRepository<UserEntity, Long> {

    // Finds a user using their email address.
    UserEntity findByEmail(String email);

    // Finds a user using their application-generated userId.
    UserEntity findByUserId(String userId);
}