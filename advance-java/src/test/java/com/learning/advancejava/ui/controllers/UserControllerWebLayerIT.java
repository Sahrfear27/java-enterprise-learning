package com.learning.advancejava.ui.controllers;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
//@TestPropertySource (locations = "/application-test.properties", properties = "server.port=8081") //This help to override properties in the application.properties

@TestPropertySource (locations = "/application-test.properties")
public class UserControllerWebLayerIT {
    //To have access to the config properties, you will need to inject it here

    @Value("${server.port}")
    private int serverPort;
    @Test
    void contextLoads(){

        log.info("Server.port:{}", serverPort);
    }
}
