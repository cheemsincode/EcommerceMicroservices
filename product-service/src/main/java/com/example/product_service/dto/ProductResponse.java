package com.example.product_service.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private Long product_id;
    private String product_name;
    private String product_description;
    private BigDecimal product_price;
    private String product_imageUrl;
    private String product_category;
    private Integer product_quantity;
    private boolean product_active;
}
