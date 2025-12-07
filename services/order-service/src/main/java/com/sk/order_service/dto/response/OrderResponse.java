package com.sk.order_service.dto.response;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderResponse(

        String orderNumber,

        String skuCode,

        BigDecimal price,

        Integer quantity

) {
}
