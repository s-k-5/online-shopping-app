package com.sk.product_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing(auditorAwareRef = "auditorProvider")
@Slf4j
public class ProductServiceApplication {

    public static void main(String[] args) {
        log.info("====================================================");
        log.info("Product Service Starting ....");

        SpringApplication.run(ProductServiceApplication.class, args);

        log.info("Product Service Started Successfully.");        
        log.info("====================================================");
    }

}