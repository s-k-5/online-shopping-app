package com.sk.microservices.inventory.dto;

import lombok.Builder;

@Builder
public record InventoryResponse
        (
                Long id,
                String skuCode,
                Integer quantity
        ) {
}
