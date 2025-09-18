package com.example.demo.service;

import com.example.demo.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product createProduct(Product p);
    Optional<Product> getProduct(Long id);
    List<Product> listProducts();
    Product updateProduct(Product p);
}
