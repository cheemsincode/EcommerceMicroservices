package com.example.order_service.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity(name="CartItem")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;
//    @ManyToOne
//    @JoinColumn(name = "user_id" , nullable = false)
    private String userId;

//    @ManyToOne
//    @JoinColumn(name = "product_product_id",  nullable = false)
    private long productId;
    private BigDecimal product_price;
    private Integer product_quantity;

    private LocalDateTime created_at;
    private LocalDateTime updated_at;
}
