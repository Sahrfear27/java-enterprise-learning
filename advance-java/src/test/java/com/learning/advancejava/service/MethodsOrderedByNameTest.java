package com.learning.advancejava.service;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.TestMethodOrder;

@Slf4j
@TestMethodOrder(MethodOrderer.MethodName.class)
public class MethodsOrderedByNameTest {

    @Test
    void testD(){
        log.info("Running Test D");
    }


    @Test
    void testA(){
        log.info("Running Test A");
    }

    @Test
    void testC(){
        log.info("Running Test C");
    }

    @Test
    void testB(){
        log.info("Running Test B");
    }

}
