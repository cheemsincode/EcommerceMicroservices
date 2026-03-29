package com.example.product_service.repository;

//import com.ecommerce.product.model.Product;
import com.example.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

//    @Query("SELECT p FROM Product WHERE LIKE p.product_active=true AND p.product_quantity > 0 AND LOWER(p.product_name)" +
//            "Like LOWER(CONCAT('%' , :keyword,'%'))")
@Query("SELECT p FROM product_table p " +
        "WHERE p.product_active = true " +
        "AND p.product_quantity > 0 " +
        "AND LOWER(p.product_name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword")String keyword);
}
