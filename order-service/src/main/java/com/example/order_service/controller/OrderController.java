package com.example.order_service.controller;


import com.example.order_service.dto.OrderResponse;
import com.example.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.order.dto.OrderResponse;
//import com.ecommerce.order.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("x-user-id") long userId){
        log.info("Received create order request for userId={}", userId);
        Optional<OrderResponse> orderResponse = orderService.createAnOrder(userId);
        if (orderResponse.isPresent()){
            log.info("Order created successfully for userId={}, orderId={}", userId, orderResponse.get().getId());
            return ResponseEntity.ok(orderResponse.get());
        }
        log.warn("Order creation failed for userId={} because the cart was empty or validation failed", userId);
        return ResponseEntity.notFound().build();
    }

}
