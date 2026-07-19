package com.learning.advancejava.service;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@Slf4j
@TestMethodOrder(MethodOrderer.Random.class)
public class MethodOrderedRandomlyTest {

    @Test
    void testA(){
        log.info("Running Test A");
    }

    @Test
    void testB(){
        log.info("Running Test B");
    }

    @Test
    void testC(){
        log.info("Running Test C");
    }

    @Test
    void testD(){
        log.info("Running Test D");
    }
}
