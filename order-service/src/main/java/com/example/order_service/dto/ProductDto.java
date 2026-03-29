package com.example.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

//    this will handle product response form product service response
    private Long product_id;
    private String product_name;
    private String product_description;
    private BigDecimal product_price;
    private String product_imageUrl;
    private String product_category;
    private Integer product_quantity;
    private boolean product_active;
}
