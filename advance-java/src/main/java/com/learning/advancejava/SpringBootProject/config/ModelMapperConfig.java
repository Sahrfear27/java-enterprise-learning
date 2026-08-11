package com.learning.advancejava.SpringBootProject.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Provides the ModelMapper bean used for object conversion.
 *
 * FLOW:
 * UserController / UserServiceImpl
 *      ↓
 * ModelMapper
 *      ↓
 * Request Model <-> DTO <-> Entity <-> Response
 *
 * This class is only responsible for ModelMapper configuration.
 */
@Configuration
public class ModelMapperConfig {

    /**
     * Registers ModelMapper as a Spring bean
     * so it can be injected into other classes.
     */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}