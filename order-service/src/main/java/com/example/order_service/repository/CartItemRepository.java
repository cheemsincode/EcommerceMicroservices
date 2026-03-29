package com.example.order_service.repository;

//import com.ecommerce.order.model.CartItem;
//import org.example.ecommerceproject.model.Product;
//import org.example.ecommerceproject.model.User;
import com.example.order_service.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Integer> {
    CartItem findByUserIdAndProductId(String userId, long productId);

    List<CartItem> findByUserId(String userId);

    void deleteByUserIdAndProductId(String userId, long productId);

    void deleteByUserId(String userId);


}
