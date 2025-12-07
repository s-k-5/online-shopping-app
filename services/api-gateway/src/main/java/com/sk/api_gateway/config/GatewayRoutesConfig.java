package com.sk.api_gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class GatewayRoutesConfig {

    @Value("${product.service.url}")
    private String PRODUCT_SERVICE_URL;

    @Value("${order.service.url}")
    private String ORDER_SERVICE_URL;

    @Value("${inventory.service.url}")
    private String INVENTORY_SERVICE_URL;

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        log.info("Gateway routes loaded successfully...");

        return builder.routes()

                .route("product_service", r -> r.path("/api/products/**")
                        .filters(f -> f
                                .rewritePath("/api/products/(?<path>.*)", "/${path}")
                                .circuitBreaker(config -> config.setName("productCB")
                                        .setFallbackUri("forward:/fallback")))
                        .uri(PRODUCT_SERVICE_URL))

                .route("order_service", r -> r.path("/api/orders/**")
                        .filters(f -> f
                                .rewritePath("/api/orders/(?<path>.*)", "/${path}")
                                .circuitBreaker(config -> config.setName("orderCB")
                                        .setFallbackUri("forward:/fallback")))
                        .uri(ORDER_SERVICE_URL))

                .route("inventory_service", r -> r.path("/api/inventories/**")
                        .filters(f -> f
                                .rewritePath("/api/inventories/(?<path>.*)", "/${path}")
                                .circuitBreaker(config -> config.setName("inventoryCB")
                                        .setFallbackUri("forward:/fallback")))
                        .uri(INVENTORY_SERVICE_URL))

                .build();

    }
}
