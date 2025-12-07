package com.sandeep.config_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigServerApplication.class, args);
        System.out.println("===========================================");
        System.out.println("        CONFIG SERVER STARTED (8888)       ");
        System.out.println("===========================================");
    }

}
