package com.example.AE4_martinez_adrian_PSP.model.categories;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // Buscar categoría por nombre
    Optional<Category> findByNameIgnoreCase(String name);
    
    // Verificar si existe una categoría
    boolean existsByName(String name);
}