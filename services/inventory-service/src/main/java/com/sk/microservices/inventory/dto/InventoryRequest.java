package com.sk.microservices.inventory.dto;

import lombok.Builder;

@Builder
public record InventoryRequest(

        String skuCode,

        Integer quantity

)
{
}
