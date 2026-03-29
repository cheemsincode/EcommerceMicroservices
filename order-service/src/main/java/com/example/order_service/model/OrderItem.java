package com.example.order_service.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity(name="orderItem_table")
@Data
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long orderItemId;
//    @ManyToOne
//    @JoinColumn(name = "product_id")
    private long  productId;
    private long quantity;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name="orderId")
    private Order order;

}
