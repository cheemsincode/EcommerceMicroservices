package com.example.order_service.interserviceconfig;


import com.example.order_service.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name="product-service" , url = "http://localhost:8082/api/products")
public interface ProductFeignClient {

    @GetMapping("/getProductById/{id}")
    public Optional<ProductDto> getProductById(@PathVariable("id") Long id);
}
