package com.microservices.productservice.repository;

import com.microservices.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
    // No need for this method - you can use findById() directly
    // Or if you want it, rename to match the entity field name:
    // int getProductCountByProductId(Long productId);
}