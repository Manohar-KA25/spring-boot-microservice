package com.programmingmanu.product_service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.programmingmanu.product_service.model.Product;

public interface ProductRepository extends MongoRepository<Product, String>{
    
}
