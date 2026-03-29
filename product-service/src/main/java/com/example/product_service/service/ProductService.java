package com.example.product_service.service;

//import com.ecommerce.product.dto.ProductRequest;
//import com.ecommerce.product.dto.ProductResponse;
//import com.ecommerce.product.model.Product;
//import com.ecommerce.product.repository.ProductRepository;
import com.example.product_service.dto.ProductRequest;
import com.example.product_service.dto.ProductResponse;
import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse addProduct(ProductRequest productRequest){
        log.info("Persisting new product with name={}", productRequest.getProduct_name());
        Product savedProduct = productRepository.save(mapProductRequestToProduct(productRequest));
        log.info("Product persisted with id={}", savedProduct.getProduct_id());
        return mapProductToProductResponse(savedProduct);
    }
    public Product mapProductRequestToProduct(ProductRequest productRequest){
        log.debug("Mapping ProductRequest to Product entity for name={}", productRequest.getProduct_name());
        Product product = new Product();
        product.setProduct_name(productRequest.getProduct_name());
        product.setProduct_price(productRequest.getProduct_price());
        product.setProduct_quantity(productRequest.getProduct_quantity());
        product.setProduct_description(productRequest.getProduct_description());
        product.setProduct_imageUrl(productRequest.getProduct_imageUrl());
        product.setProduct_category(productRequest.getProduct_category());
        return product;
    }

    public List<ProductResponse> fetchAllProducts(){
        log.info("Fetching all products from repository");
        List<ProductResponse> products = productRepository.findAll().stream()
                .map(this::mapProductToProductResponse)
                .collect(Collectors.toList());
        log.info("Fetched {} products from repository", products.size());
        return products;
    }

    public ProductResponse mapProductToProductResponse(Product product){
        log.debug("Mapping Product entity to ProductResponse for id={}", product.getProduct_id());
        ProductResponse productResponse = new ProductResponse();
        productResponse.setProduct_id(product.getProduct_id());
        productResponse.setProduct_name(product.getProduct_name());
        productResponse.setProduct_price(product.getProduct_price());
        productResponse.setProduct_quantity(product.getProduct_quantity());
        productResponse.setProduct_description(product.getProduct_description());
        productResponse.setProduct_imageUrl(product.getProduct_imageUrl());
        productResponse.setProduct_category(product.getProduct_category());
        return  productResponse;
    }

//   public void UpdateProduct(ProductRequest productRequest){
//        Product currentProduct = productRepository.findById(mapProductRequestToProduct().getProduct_id());
//
//   }
    public ProductResponse updateProduct(Long id , ProductRequest productRequest){
        log.info("Updating product for id={}", id);
        return productRepository.findById(id).map(existingProduct -> {
            log.debug("Existing product found for id={}, applying incoming changes", id);
            updateProductFromProductRequest(existingProduct , productRequest);
            Product savedProduct = productRepository.save(existingProduct);
            log.info("Product updated successfully for id={}", id);
            return mapProductToProductResponse(savedProduct);
        }).orElseGet(() -> {
            log.warn("Product update aborted because id={} was not found", id);
            return null;
        });
    }

    public void updateProductFromProductRequest(Product product, ProductRequest productRequest){
        log.debug("Updating mutable product fields for id={}", product.getProduct_id());
        product.setProduct_name(productRequest.getProduct_name());
        product.setProduct_price(productRequest.getProduct_price());
        product.setProduct_quantity(productRequest.getProduct_quantity());
        product.setProduct_description(productRequest.getProduct_description());
        product.setProduct_imageUrl(productRequest.getProduct_imageUrl());
        product.setProduct_category(productRequest.getProduct_category());

    }

    public List<ProductResponse> searchProduct(String keyword){
        log.info("Searching products using keyword={}", keyword);
        List<ProductResponse> products = productRepository.searchProducts(keyword).stream()
                .map(this::mapProductToProductResponse)
                .collect(Collectors.toList());
        log.info("Search completed for keyword={}, matchedCount={}", keyword, products.size());
        return products;
    }

    public ProductResponse getProductById(Long id) {
        log.info("Fetching product by id={}", id);
        ProductResponse response = productRepository.findById(id).map(this::mapProductToProductResponse).orElse(null);
        if (response == null) {
            log.warn("Product not found for id={}", id);
        } else {
            log.info("Product fetched successfully for id={}", id);
        }
        return response;
    }
}
