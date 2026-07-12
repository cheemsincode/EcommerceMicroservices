package com.example.api_gateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;

import java.time.Instant;
import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/fallback")
public class GatewayFallbackController {

    private static final Logger log = LoggerFactory.getLogger(GatewayFallbackController.class);

    @RequestMapping("/{serviceName}")
    public ResponseEntity<Map<String, Object>> serviceFallbackForAnyMethod(
            @PathVariable String serviceName,
            ServerWebExchange exchange) {
        String path = resolveOriginalPath(exchange);
        log.warn("Gateway fallback triggered for serviceName={}, path={}", serviceName, path);

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of(
                        "timestamp", Instant.now().toString(),
                        "status", HttpStatus.SERVICE_UNAVAILABLE.value(),
                        "error", "Service Unavailable",
                        "message", serviceName + " is temporarily unavailable. Please try again later.",
                        "path", path
                ));
    }

    @SuppressWarnings("unchecked")
    private String resolveOriginalPath(ServerWebExchange exchange) {
        Set<URI> originalUris = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
        if (originalUris == null || originalUris.isEmpty()) {
            return exchange.getRequest().getURI().getPath();
        }

        URI originalUri = new LinkedHashSet<>(originalUris).iterator().next();
        return originalUri.getPath();
    }
}
