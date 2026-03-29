package com.example.product_service.controller;


import com.example.product_service.dto.ProductRequest;
import com.example.product_service.dto.ProductResponse;
import com.example.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
//import com.ecommerce.product.dto.ProductRequest;
//import com.ecommerce.product.dto.ProductResponse;
//import com.ecommerce.product.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final ProductService productService;

    @PostMapping("/addProduct")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest productRequest){
        log.info("Received create product request for name={}, category={}",
                productRequest.getProduct_name(), productRequest.getProduct_category());
        ProductResponse response = productService.addProduct(productRequest);
        log.info("Product created successfully with id={}", response.getProduct_id());
        return ResponseEntity.created(URI.create("/api/product")).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest){
        log.info("Received update product request for id={}", id);
        ProductResponse response = productService.updateProduct(id, productRequest);
        if (response == null) {
            log.warn("Product update failed because product id={} was not found", id);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        log.info("Product updated successfully for id={}", id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/allProducts")
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        log.info("Received fetch all products request");
        List<ProductResponse> products = productService.fetchAllProducts();
        log.info("Returning {} products", products.size());
        return ResponseEntity.ok(products);
    }

    @GetMapping("/getProductById/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id){
        log.info("Received fetch product by id request for id={}", id);
        ProductResponse productResponse = productService.getProductById(id);
        if(productResponse == null){
            log.warn("Product not found for id={}", id);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        log.info("Returning product details for id={}", id);
        return new ResponseEntity<>(productResponse, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword){
        log.info("Received product search request for keyword={}", keyword);
        List<ProductResponse> products = productService.searchProduct(keyword);
        log.info("Search completed for keyword={}, matchedCount={}", keyword, products.size());
        return ResponseEntity.ok(products);
    }
}
