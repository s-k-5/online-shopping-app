package com.sk.microservices.inventory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class InventoryServiceApplication {

    public static void main(String[] args) {

        log.info("***************************************************");
        log.info("Inventory Service Starting ...");


        SpringApplication.run(InventoryServiceApplication.class, args);

        log.info("Inventory Service Started Successfully.");
        log.info("***************************************************");
    }

}
