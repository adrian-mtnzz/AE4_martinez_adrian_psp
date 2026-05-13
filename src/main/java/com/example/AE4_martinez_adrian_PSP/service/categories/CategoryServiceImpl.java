package com.example.AE4_martinez_adrian_PSP.service.categories;

import com.example.AE4_martinez_adrian_PSP.model.categories.Category;
import com.example.AE4_martinez_adrian_PSP.model.categories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    
    // Buscar todas las categorías
    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    
    // Buscar categoría por ID
    @Override
    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }
    
    // Crear una categoría nueva
    @Override
    public Category save(Category category) {
        validateCategory(category);
        return categoryRepository.save(category);
    }
    
    // Actualizar una categoría
    @Override
    public Category update(Long id, Category category) {
        
        // Obtener la categoría si existe en la bdd
        return categoryRepository.findById(id).map(existing -> {
            
            // Validar nombre
            validateCategory(category);
            
            // Actualizar campos
            existing.setName(category.getName());
            existing.setDescription(category.getDescription());
            
            // Guardar campos actualizados
            return categoryRepository.save(existing);
            
        }).orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
    }
    
    // Eliminar categoría por ID
    @Override
    public void deleteById(Long id) {
        
        // Comprobar si existe la categoría
        if (!categoryRepository.existsById(id)) {
            throw new IllegalArgumentException("Categoría no encontrada");
        }
        
        categoryRepository.deleteById(id);
    }
    
    // Buscar categoría por nombre
    @Override
    public Optional<Category> findByName(String name) {
        return categoryRepository.findByNameIgnoreCase(name);
    }
    
    // Verificar si existe una categoría con ese nombre
    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }
    
    // Metodo interno de validaciones
    private void validateCategory(Category category) {
        
        if (category.getName() == null || category.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        
        Optional<Category> existingCategory = categoryRepository.findByNameIgnoreCase(category.getName());
        
        if (existingCategory.isPresent() && !existingCategory.get().getName().equals(category.getName().trim())) {
            throw new IllegalArgumentException("La categoría ya existe");
        }
    }
}