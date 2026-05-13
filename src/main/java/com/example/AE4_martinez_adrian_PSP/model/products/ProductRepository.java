package com.example.AE4_martinez_adrian_PSP.model.products;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Buscar productos por nombre
    List<Product> findByNameIgnoreCase(String name);
    
    // Buscar productos por categoría
    List<Product> findByCategoryName(String name);
    
    // Buscar productos con descuento mayor
    List<Product> findByDiscountGreaterThan(Integer discount);
    
    // Buscar productos con stock menor
    List<Product> findByStockLessThan(Integer stock);
    
}