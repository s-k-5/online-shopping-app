package com.sk.product_service.dto.response;

import lombok.Builder;

@Builder
public record InventoryAddResponse(
        String skuCode,
        Integer quantity

) {
}
