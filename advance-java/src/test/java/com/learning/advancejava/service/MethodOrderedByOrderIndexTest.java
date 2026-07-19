package com.learning.advancejava.service;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


/*
This will execute the test base of the order they were specified
* */
@Slf4j

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MethodOrderedByOrderIndexTest {
    @Order(1)
    @Test
    void testD(){
        log.info("Running Test D");
    }
    @Order(4)
    @Test
    void testA(){
        log.info("Running Test A");
    }

    @Order(3)
    @Test
    void testC(){
        log.info("Running Test C");
    }

    @Order(2)
    @Test
    void testB(){
        log.info("Running Test B");
    }
}
