package com.sk.microservices.inventory.mapper;

import com.sk.microservices.inventory.dto.InventoryAddResponse;
import com.sk.microservices.inventory.dto.InventoryRequest;
import com.sk.microservices.inventory.dto.InventoryResponse;
import com.sk.microservices.inventory.model.Inventory;

public class InventoryMapper {
    private InventoryMapper() {
    }

    public static Inventory toEntity(InventoryRequest request) {
        return Inventory.builder()
                .skuCode(request.skuCode())
                .quantity(request.quantity())
                .build();
    }

    public static InventoryResponse toDto(Inventory inventory) {
        return InventoryResponse.builder()
                .id(inventory.getId())
                .skuCode(inventory.getSkuCode())
                .quantity(inventory.getQuantity())
                .build();
    }

    public static InventoryAddResponse toInventoryAddResponse(Inventory inventory) {
        return InventoryAddResponse.builder()
                .skuCode(inventory.getSkuCode())
                .quantity(inventory.getQuantity())
                .build();
    }
}
