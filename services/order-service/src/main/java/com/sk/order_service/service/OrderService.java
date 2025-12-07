package com.sk.order_service.service;

import com.sk.order_service.dto.request.OrderRequest;
import com.sk.order_service.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse placeOrder(OrderRequest request);

    List<OrderResponse> getAllOrders();
}
