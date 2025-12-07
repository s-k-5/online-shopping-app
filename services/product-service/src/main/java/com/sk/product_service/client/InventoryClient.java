package com.sk.product_service.client;

import com.sk.product_service.dto.response.InventoryAddResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.PostExchange;

public interface InventoryClient {

    @PostExchange(url = "/api/inventories/add")
    @CircuitBreaker(name = "product", fallbackMethod = "fallbackMethod")
    InventoryAddResponse addToInventory(@RequestParam String skuCode, @RequestParam Integer quantity);

    default InventoryAddResponse fallbackMethod(String skuCode, Integer quantity, Throwable throwable) {
        return new InventoryAddResponse(skuCode, quantity);
    }

}
