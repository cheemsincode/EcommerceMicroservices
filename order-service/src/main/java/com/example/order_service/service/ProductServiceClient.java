package com.example.order_service.service;

import com.example.order_service.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductServiceClient {

//    here this is a product service client we talk to product service and get the details
//    now if we get product details from product service where will be storing all these
//    so we have to go and create a productDto here;

    private final RestTemplate resttemplate;
    private final String productServiceURL = "http://localhost:8082/api/products";

    public Optional<ProductDto> getProductById(Long id) {
        ProductDto productDto = resttemplate.getForObject(productServiceURL + "/" + "getProductById" + "/" + id, ProductDto.class);
        return Optional.of(productDto);
    }


}
