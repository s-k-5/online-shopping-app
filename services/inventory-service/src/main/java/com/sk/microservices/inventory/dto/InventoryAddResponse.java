package com.sk.microservices.inventory.dto;

import lombok.Builder;

@Builder
public record InventoryAddResponse(
        String skuCode,
        Integer quantity

) {
}
