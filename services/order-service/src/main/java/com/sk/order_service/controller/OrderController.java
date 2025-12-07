package com.sk.order_service.controller;

import com.sk.order_service.dto.request.OrderRequest;
import com.sk.order_service.dto.response.OrderResponse;
import com.sk.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request) {
        log.info("[Api Call]: Request to place new order with data [{}]", request);

        OrderResponse response = orderService.placeOrder(request);

        log.info("[Api Success]: Order Placed with orderNumber: {}", response.orderNumber());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        log.info("[Api Call]: fetching all orders");
        List<OrderResponse> response = orderService.getAllOrders();

        log.info("[Api Success]: all order fetched with total count: {}", response.size());

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
