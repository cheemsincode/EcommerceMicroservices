package com.example.order_service.controller;


import com.example.order_service.config.CorrelationIdFilter;
import com.example.order_service.dto.CartItemRequest;
import com.example.order_service.dto.CartItemsResponse;
import com.example.order_service.model.CartItem;
import com.example.order_service.service.CartItemService;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.orde.dto.CartItemRequest;
//import com.ecommerce.order.model.CartItem;
//import com.ecommerce.order.service.CartItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private static final Logger log = LoggerFactory.getLogger(CartController.class);
    private final CartItemService cartService;

    @PostMapping("/addingToCart")
    public ResponseEntity<String> addToCart(@RequestHeader("x_user_id") String user_id ,
                                            @RequestBody CartItemRequest cartRequest){

            log.info("Received add to cart request for userId={}, productId={}, quantity={}",
                    user_id, cartRequest.getProductId(), cartRequest.getQuantity());

            boolean check = cartService.addToCart(user_id , cartRequest);
            if(!check){
                log.warn("Add to cart failed for userId={}, productId={}", user_id, cartRequest.getProductId());
                return ResponseEntity.badRequest().body("Product not found or User not found or stock is not available");
            }
            log.info("Add to cart completed for userId={}, productId={}", user_id, cartRequest.getProductId());
            return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/allItems")
    public ResponseEntity<CartItemsResponse> getAllCartItems(
            @RequestHeader("x_user_id") long userId
    ){
        log.info("Received fetch cart items request for userId={}", userId);
        List<CartItem> allItems = cartService.getAllCartItemByUserId(userId);
        String requestId = MDC.get(CorrelationIdFilter.CORRELATION_ID_KEY);
        if(allItems.size()<=0){
            log.warn("No cart items found for userId={}", userId);
            return ResponseEntity.ok(new CartItemsResponse(
                    "No cart items found for userId=" + userId,
                    requestId,
                    allItems
            ));
        }
        log.info("Returning {} cart items for userId={}", allItems.size(), userId);
        return ResponseEntity.ok(new CartItemsResponse(
                "Cart items fetched successfully",
                requestId,
                allItems
        ));
    }

    @DeleteMapping("/deleteItem/{id}")
    public ResponseEntity<String> removeItemFromCart(@RequestHeader("x_user_id") String user_id, @PathVariable Long id){
        log.info("Received remove from cart request for userId={}, productId={}", user_id, id);
        boolean delete = cartService.removeItemFromCart(user_id , id);

        if(delete){
            log.info("Removed productId={} from cart for userId={}", id, user_id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        log.warn("Failed to remove productId={} from cart for userId={} because item was not found", id, user_id);
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

}
