package com.example.order_service.model;

import com.example.order_service.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
//import com.ecommerce.order.enums.OrderStatus;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity(name = "order_table")
@Data
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long orderId;

//    @ManyToOne
//    @JoinColumn(name="userId")
    private long userId;

    @Enumerated(EnumType.STRING)
    private OrderStatus status =  OrderStatus.PENDING;

    @OneToMany(mappedBy="order", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    private BigDecimal totalPrice;

    @CreationTimestamp
    private LocalDateTime orderCreatedDate;

    @UpdateTimestamp
    private LocalDateTime orderUpdatedDate;
}
