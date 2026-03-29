package com.example.order_service.dto;

import com.example.order_service.enums.OrderStatus;
import lombok.Data;
//import com.ecommerce.order.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {

    private String id;
    private BigDecimal totalamount;
    private OrderStatus orderstatus;
    private List<OrderItemDto> items;
    private LocalDateTime createdAt;
}
