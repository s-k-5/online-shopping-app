package com.sk.api_gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class ApiGatewayApplication {

    public static void main(String[] args) {

        log.info("====================================================");
        log.info("Api Gateway Starting ....");

        SpringApplication.run(ApiGatewayApplication.class, args);

        log.info("Api Gateway Started Successfully.");
        log.info("====================================================");
    }

}
