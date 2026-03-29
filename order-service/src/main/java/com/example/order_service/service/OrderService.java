package com.example.order_service.service;

import com.example.order_service.dto.OrderItemDto;
import com.example.order_service.dto.OrderResponse;
import com.example.order_service.enums.OrderStatus;
import com.example.order_service.model.CartItem;
import com.example.order_service.model.Order;
import com.example.order_service.model.OrderItem;
import com.example.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.order.dto.OrderItemDto;
//import com.ecommerce.order.dto.OrderResponse;
//import com.ecommerce.order.enums.OrderStatus;
//import com.ecommerce.order.model.CartItem;
//import com.ecommerce.order.model.Order;
//import com.ecommerce.order.model.OrderItem;
////import org.example.ecommerceproject.model.User;
//import com.ecommerce.order.repository.OrderRepository;
//import org.example.ecommerceproject.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

//    to validate cartItems we CartService to Access cartitems

    private final CartItemService cartItemService;
    private final OrderRepository orderRepository;
//    private final UserRepository userRepository;

    public Optional<OrderResponse> createAnOrder(long userId) {
        log.info("Starting order creation workflow for userId={}", userId);

//        Validate for CartItems
        List<CartItem> cartItems = cartItemService.getAllCartItemByUserId(userId);
        if(cartItems.isEmpty()){
            log.warn("Order creation aborted because cart is empty for userId={}", userId);
            return Optional.empty();
        }
        log.info("Cart validation passed for userId={}, itemCount={}", userId, cartItems.size());
//        validate for user
//        Optional<User> userOpt = Optional.of(userRepository.getById(Math.toIntExact(userId)));
//        if (userOpt.isEmpty()){
//            return Optional.empty();
//        }
//        if all goes ok catch the user
//        User user = userOpt.get();
//        we need to calculate the total price of all the cartitem in cart of user
//        as we already having the list so will just go on iterating and summing
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getProduct_price)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        log.info("Calculated order total for userId={}, totalPrice={}", userId, totalPrice);
//      Now we go on Creating  order
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CREATED);
        order.setTotalPrice(totalPrice);
//        As we Still needs to save orderitems in order so will go converting cartitem into orderItems
        List<OrderItem> orderItems = cartItems.stream().map(cartItem ->  {
            OrderItem orderItem = new OrderItem();
            orderItem.setPrice(cartItem.getProduct_price());
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setQuantity(cartItem.getProduct_quantity());
            orderItem.setOrder(order);
            return orderItem;
        }).collect(Collectors.toUnmodifiableList());
        order.setOrderItems(orderItems);
        log.info("Mapped {} cart items to order items for userId={}", orderItems.size(), userId);

//        now just save the order
        orderRepository.save(order);
        log.info("Order persisted successfully for userId={}, orderId={}", userId, order.getOrderId());

//        we need to clear the cart how to do it , basically delete cartitems of user from CartItemService
        cartItemService.clearCart(String.valueOf(userId));
        log.info("Cart cleanup completed after order creation for userId={}", userId);
//        Now we need to send the OrderResponse so we need to convert the order into order response
        OrderResponse response = mapToOrderResponse(order);
        log.info("Order creation workflow completed for userId={}, orderId={}", userId, response.getId());
        return Optional.of(response);

    }
    private  OrderResponse mapToOrderResponse(Order order){
        log.debug("Mapping Order entity to OrderResponse for orderId={}", order.getOrderId());
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(String.valueOf(order.getOrderId()));
        orderResponse.setTotalamount(order.getTotalPrice());
        orderResponse.setOrderstatus(order.getStatus());
        orderResponse.setCreatedAt(order.getOrderCreatedDate());
        orderResponse.setItems(order.getOrderItems().stream()
                .map(orderItem -> {
                    OrderItemDto orderItemDto = new OrderItemDto();
                    orderItemDto.setId(orderItem.getOrderItemId());
                    orderItemDto.setPrice(orderItem.getPrice());
                    orderItemDto.setQuantity(Math.toIntExact(orderItem.getQuantity()));
                    orderItemDto.setProductId(orderItem.getProductId());
                    return orderItemDto;
                }).collect(Collectors.toList()));
        log.debug("Mapped OrderResponse for orderId={} with itemCount={}",
                order.getOrderId(), orderResponse.getItems().size());
        return orderResponse;
    }
}
