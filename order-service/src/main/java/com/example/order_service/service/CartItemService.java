package com.example.order_service.service;

import com.example.order_service.dto.CartItemRequest;
import com.example.order_service.dto.ProductDto;
import com.example.order_service.dto.userdto;
import com.example.order_service.httpInterfaceConfigs.ProductServiceHttpClient;
import com.example.order_service.httpInterfaceConfigs.UserServiceHttpClient;
import com.example.order_service.interserviceconfig.ProductFeignClient;
import com.example.order_service.interserviceconfig.UserFeignClient;
import com.example.order_service.model.CartItem;
import com.example.order_service.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.order.dto.CartItemRequest;
//import com.ecommerce.order.model.CartItem;
//import org.example.ecommerceproject.model.Product;
//import org.example.ecommerceproject.model.User;
//import com.ecommerce.order.repository.CartItemRepository;
//import org.example.ecommerceproject.repository.ProductRepository;
//import org.example.ecommerceproject.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartItemService {

    private static final Logger log = LoggerFactory.getLogger(CartItemService.class);

//    All the things are commented are basically Monolith application
//    as we know in microservice we have divided a monolith architecture into different services

////    here we will be needing product repo to check if product exist with cartRequest.getId() or not
//    private final ProductRepository productRepository;
////    Now we will need userRepo to check whether user exist with that given user id or not
//    private final UserRepository userRepository;
//    now we need cartitemRepo to save or create cart against that user containing the product as per request
    private final CartItemRepository cartItemRepository;
//    private final RestTemplate restTemplate;
//    private final ProductServiceClient productServiceClient;
//    private final UserServiceClient userServiceClient;
//    private final ProductFeignClient productFeignClient;
//    private final UserFeignClient userFeignClient;
    private final ProductServiceHttpClient productServiceHttpClient;
    private final UserServiceHttpClient userServiceHttpClient;



    public boolean addToCart(String userId, CartItemRequest cartRequest) {
        log.info("Starting add to cart workflow for userId={}, productId={}, quantity={}",
                userId, cartRequest.getProductId(), cartRequest.getQuantity());
//        Look up whether product exist or not so just find product by its id ,
//        so we need productRepository to fetch it
//        as product will be returning Optional Product
//         Optional<Product> productOpt = productRepository.findById(cartRequest.getProductId());
////         if product not exist simply go back and throw error
//         if(productOpt.isEmpty()) return false;


//        now here we need to look if product exist or not , if exis take it out and check the quantity
//        how do we do that we need to call Product-Service Rest endpoints here
//        Optional<ProductDto> Optproduct = productServiceClient.getProductById(cartRequest.getProductId());
//        Optional<ProductDto> Optproduct = productFeignClient.getProductById(cartRequest.getProductId());
        Optional<ProductDto> Optproduct = productServiceHttpClient.getProductById(cartRequest.getProductId());
        if (Optproduct.isEmpty()) {
            log.warn("Product validation failed during add to cart for productId={}", cartRequest.getProductId());
            return false;
        }
        ProductDto existingProduct = Optproduct.get();
        log.info("Product validation passed for productId={}, availableQuantity={}",
                cartRequest.getProductId(), existingProduct.getProduct_quantity());
        if(existingProduct.getProduct_quantity() < cartRequest.getQuantity()){
            log.warn("Insufficient stock for productId={}, requestedQuantity={}, availableQuantity={}",
                    cartRequest.getProductId(), cartRequest.getQuantity(), existingProduct.getProduct_quantity());
            return false;
        }


//        Now ill need to look if user exist or not if exist then take it out and check the quantity
//        Optional<userdto> optUser = userServiceClient.getUserById(userId);
//        Optional<userdto> optUser = userFeignClient.getUserById(userId);
        Optional<userdto> optUser = userServiceHttpClient.getUserById(userId);
        if (optUser.isEmpty()) {
            log.warn("User validation failed during add to cart for userId={}", userId);
            return false;
        }
        userdto user = optUser.get();
        log.info("User validation passed for userId={}, email={}", userId, user.getEmail());



//        now check whether product quantity is less than or not if not go back
//        Product existingproduct = productOpt.get();
//        if(existingproduct.getProduct_quantity() < cartRequest.getQuantity()){ return false; }
//
////        now we have to if user exist or not
//        Optional<User> userOpt = userRepository.findById(Math.toIntExact(userId));;
//        if (userOpt.isEmpty()) return false;
//
//        User user = userOpt.get();
//        Now here main logic goes if user contains product in cart then we just need to update it ;
//        else
//            will go creating new one
//        so basically how do we now that , we need to check in cartItemRepository if user and product exist
//                then we got it , will just update the cartItem things;
//        else we need to create one  , and to check we need to create our own query as we do not have this query provided
        CartItem existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, cartRequest.getProductId());
        if(existingCartItem != null){
            log.info("Existing cart item found for userId={}, productId={}. Updating quantity.",
                    userId, cartRequest.getProductId());
//            here we update the existing cart item
            existingCartItem.setProduct_quantity(Math.toIntExact(existingCartItem.getProduct_quantity() + cartRequest.getQuantity()));
//            existingCartItem.setProduct_price(BigDecimal.valueOf(1000.99));
            existingCartItem.setProduct_price(existingCartItem.getProduct_price());
            cartItemRepository.save(existingCartItem);
            log.info("Cart item updated successfully for userId={}, productId={}, newQuantity={}",
                    userId, cartRequest.getProductId(), existingCartItem.getProduct_quantity());
        }else {
            log.info("No existing cart item found for userId={}, productId={}. Creating new cart item.",
                    userId, cartRequest.getProductId());
//            here we have to create new one if one does not exist
            CartItem cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(cartItem.getProductId());
            cartItem.setProduct_price(existingProduct.getProduct_price());
            cartItem.setProduct_quantity(Math.toIntExact(cartRequest.getQuantity()));
            cartItemRepository.save(cartItem);
            log.info("Cart item created successfully for userId={}, productId={}", userId, cartRequest.getProductId());

        }
//        so after all set and cartitem is created with user and product so returning true
        log.info("Add to cart workflow completed for userId={}, productId={}", userId, cartRequest.getProductId());
        return true;
    }

//    basically here i have to get cartitems of that logged in user ,
    public List<CartItem> getAllCartItemByUserId(long userId) {
//        will check if user exist or not with that userID
//        Optional<User>  userExist = userRepository.findById(Math.toIntExact(userId));
//        User user = userExist.get();
//        List<CartItem> allItemsOfUser = cartItemRepository.findByUser(user);
//        return  allItemsOfUser;
//        so its basically first finding user then its cardItems else return empty list
        log.info("Fetching cart items for userId={}", userId);
        List<CartItem> cartItems = cartItemRepository.findByUserId(String.valueOf(userId));
        log.info("Fetched {} cart items for userId={}", cartItems.size(), userId);
        return cartItems;
    }

    public boolean removeItemFromCart(String userId, Long productId) {
        log.info("Removing cart item for userId={}, productId={}", userId, productId);
//        Optional<Product> productOpt = productRepository.findById(productId);
//        Optional<User> userOpt = userRepository.findById(Math.toIntExact(userId));
        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);
        if(cartItem != null){
            cartItemRepository.deleteByUserIdAndProductId(userId ,productId);
            log.info("Cart item removed successfully for userId={}, productId={}", userId, productId);
            return true;
        }
        log.warn("Cart item removal skipped because userId={}, productId={} was not found", userId, productId);
        return false;
    }

    public void clearCart(String userId) {
        log.info("Clearing cart for userId={}", userId);
        cartItemRepository.deleteByUserId(userId);
        log.info("Cart cleared for userId={}", userId);
    }
}
