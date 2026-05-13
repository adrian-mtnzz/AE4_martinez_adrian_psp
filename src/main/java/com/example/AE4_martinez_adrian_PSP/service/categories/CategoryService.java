package com.example.AE4_martinez_adrian_PSP.service.categories;

import com.example.AE4_martinez_adrian_PSP.model.categories.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    
    // Create
    Category save(Category category);
    
    // Read
    List<Category> findAll();
    Optional<Category> findById(Long id);
    Optional<Category> findByName(String name);
    boolean existsByName(String name);
    
    // Update
    Category update(Long id, Category category);
    
    // Delete
    void deleteById(Long id);
}
