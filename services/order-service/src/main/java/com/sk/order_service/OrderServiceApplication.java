package com.sk.order_service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@Slf4j
public class OrderServiceApplication {

	public static void main(String[] args) {

        log.info("***************************************************");
        log.info("Order Service Starting ...");

		SpringApplication.run(OrderServiceApplication.class, args);

        log.info("Order Service Started Successfully.");
        log.info("***************************************************");
	}

}
