package com.sk.order_service.service.impl;

import com.sk.order_service.InventoryClient;
import com.sk.order_service.dto.request.OrderRequest;
import com.sk.order_service.dto.response.OrderResponse;
import com.sk.order_service.entity.Order;
import com.sk.order_service.event.OrderPlacedEvent;
import com.sk.order_service.exception.custom.ResourceNotFoundException;
import com.sk.order_service.mapper.OrderMapper;
import com.sk.order_service.repository.OrderRepository;
import com.sk.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;


    @Override
    public OrderResponse placeOrder(OrderRequest request) {

        // trigger events using kafka after successful order - Notification service
        // trigger kafka event to decrease the quantity -  inventory service

        log.info("order place request for item with skuCode: {}", request.skuCode());

        // First test the product from inventory if present, then start the order placement process
        var isProductInStock = inventoryClient.isInStock(request.skuCode(), request.quantity());

        if (isProductInStock) {
            Order order = OrderMapper.toEntity(request);

            // create order and save to db
            Order savedOrder = orderRepository.save(order);
            log.info("Order placed successfully with orderNumber: {}", savedOrder.getOrderNumber());

            // Send the message to Kafka Topic: "order-placed" to notification service:
            // creating order event:
            OrderPlacedEvent orderPlacedEvent = new OrderPlacedEvent(savedOrder.getOrderNumber(), request.userDetails().email());

            log.info("Start - sending OrderPlacedEvent: [{}] to kafka topic: order-placed ", orderPlacedEvent);
            kafkaTemplate.send("order-placed", orderPlacedEvent);

            log.info("End - sending OrderPlacedEvent: [{}] to kafka topic: order-placed ", orderPlacedEvent);

            return OrderMapper.toDto(savedOrder);
        } else {
            throw new ResourceNotFoundException("Product is currently Out Of Stock with skuCode: " + request.skuCode());
        }

    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();

        return orders.stream().map(OrderMapper::toDto).toList();
    }
}
