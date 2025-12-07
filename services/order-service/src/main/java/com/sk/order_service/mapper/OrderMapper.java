package com.sk.order_service.mapper;

import com.sk.order_service.dto.request.OrderRequest;
import com.sk.order_service.dto.response.OrderResponse;
import com.sk.order_service.entity.Order;

import java.util.UUID;

public class OrderMapper {

    private OrderMapper() {

    }

    public static OrderResponse toDto(Order order) {
        return OrderResponse.builder()
                .orderNumber(order.getOrderNumber())
                .skuCode(order.getSkuCode())
                .price(order.getPrice())
                .quantity(order.getQuantity())
                .build();
    }

    public static Order toEntity(OrderRequest request) {
        return Order.builder()
                .orderNumber(UUID.randomUUID().toString())
                .skuCode(request.skuCode())
                .price(request.price())
                .quantity(request.quantity())
                .build();
    }
}
