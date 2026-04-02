package com.example.order_service.dto;

import com.example.order_service.model.CartItem;

import java.util.List;

public record CartItemsResponse(
        String message,
        String requestId,
        List<CartItem> items
) {
}
