package com.sk.microservices.inventory.dto;

import lombok.Builder;

@Builder
public record InventoryUpdateResponse(
        String skuCode,
        Integer quantity,
        String message

) {
}
