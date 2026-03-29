package com.example.order_service.httpInterfaceConfigs;

import com.example.order_service.dto.ProductDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.Optional;

@HttpExchange
public interface ProductServiceHttpClient {
    @GetExchange("/getProductById/{id}")
    public Optional<ProductDto> getProductById(@PathVariable("id") Long id);
}
