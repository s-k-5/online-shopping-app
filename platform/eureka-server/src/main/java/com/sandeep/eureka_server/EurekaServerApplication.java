package com.sandeep.eureka_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerApplication.class, args);
        System.out.println("===========================================");
        System.out.println("        EUREKA SERVER STARTED (8761)       ");
        System.out.println("===========================================");
	}

}
