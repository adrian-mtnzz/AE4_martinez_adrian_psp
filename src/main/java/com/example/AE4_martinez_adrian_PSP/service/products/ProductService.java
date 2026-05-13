package com.example.AE4_martinez_adrian_PSP.service.products;

import com.example.AE4_martinez_adrian_PSP.model.products.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    // Create
    Product save(Product product);
    
    // Read
    List<Product> findAll();
    Optional<Product> findById(Long id);
    List<Product> findByCategoryName(String name);
    List<Product> findByDiscountGreaterThan(Integer discount);
    List<Product> findByStockLessThan(Integer stock);
    List<Product> findByNameContaining(String name);
    
    // Update
    Product update(Long id, Product product);
    
    // Delete
    void deleteById(Long id);
}
