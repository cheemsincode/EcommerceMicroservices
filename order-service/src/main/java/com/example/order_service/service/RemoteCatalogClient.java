package com.example.order_service.service;

import com.example.order_service.dto.ProductDto;
import com.example.order_service.dto.userdto;
import com.example.order_service.httpInterfaceConfigs.ProductServiceHttpClient;
import com.example.order_service.httpInterfaceConfigs.UserServiceHttpClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RemoteCatalogClient {

    private static final Logger log = LoggerFactory.getLogger(RemoteCatalogClient.class);

    private final ProductServiceHttpClient productServiceHttpClient;
    private final UserServiceHttpClient userServiceHttpClient;

    @CircuitBreaker(name = "productServiceCircuitBreaker", fallbackMethod = "productFallback")
    public Optional<ProductDto> getProductById(Long productId) {
        return productServiceHttpClient.getProductById(productId);
    }

    @CircuitBreaker(name = "userServiceCircuitBreaker", fallbackMethod = "userFallback")
    public Optional<userdto> getUserById(String userId) {
        return userServiceHttpClient.getUserById(userId);
    }

    private Optional<ProductDto> productFallback(Long productId, Throwable throwable) {
        log.warn("Product service lookup failed or circuit is open for productId={}: {}",
                productId, throwable.getMessage());
        return Optional.empty();
    }

    private Optional<userdto> userFallback(String userId, Throwable throwable) {
        log.warn("User service lookup failed or circuit is open for userId={}: {}",
                userId, throwable.getMessage());
        return Optional.empty();
    }
}
