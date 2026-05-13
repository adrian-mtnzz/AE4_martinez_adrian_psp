package com.example.AE4_martinez_adrian_PSP.service.products;

import com.example.AE4_martinez_adrian_PSP.model.categories.Category;
import com.example.AE4_martinez_adrian_PSP.model.categories.CategoryRepository;
import com.example.AE4_martinez_adrian_PSP.model.products.Product;
import com.example.AE4_martinez_adrian_PSP.model.products.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    
    // Buscar todos los productos
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    // Buscar un producto por ID
    @Override
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }
    
    // Crear un producto
    @Override
    public Product save(Product product) {
        validateProduct(product);
        return productRepository.save(product);
    }
    
    // Actualizar un producto
    @Override
    public Product update(Long id, Product product) {
        
        // Comprobar si existe el producto
        return productRepository.findById(id).map(existing -> {
            
            // Validar cambios
            validateProduct(product);
            
            // Actualizar campos
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            existing.setBasePrice(product.getBasePrice());
            existing.setDiscount(product.getDiscount());
            existing.setStock(product.getStock());
            existing.setCategory(product.getCategory());
            
            // Guardar cambios en el producto
            return productRepository.save(existing);
        }).orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
    }
    
    // Eliminar un producto
    @Override
    public void deleteById(Long id) {
        
        // Comprobar que el producto existe
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Producto no encontrado");
        }
        productRepository.deleteById(id);
    }
    
    // Buscar un producto por nombre de categoría
    @Override
    public List<Product> findByCategoryName(String name) {
        return productRepository.findByCategoryName(name);
    }
    
    // Buscar un producto por descuento superior a x
    @Override
    public List<Product> findByDiscountGreaterThan(Integer discount) {
        return productRepository.findByDiscountGreaterThan(discount);
    }
    
    // Buscar un producto por stock inferior a x
    @Override
    public List<Product> findByStockLessThan(Integer stock) {
        return productRepository.findByStockLessThan(stock);
    }
    
    // Buscar un producto por nombre
    @Override
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameIgnoreCase(name);
    }
    
    // Metodo interno para validar un producto
    private void validateProduct(Product product) {
        
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        
        if (product.getBasePrice() == null || product.getBasePrice() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        
        if (product.getStock() == null || product.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        
        if (product.getDiscount() != null && (product.getDiscount() < 0 || product.getDiscount() > 100)) {
            throw new IllegalArgumentException("Descuento inválido");
        }
        
        if (product.getCategory() == null || product.getCategory().getId() == null) {
            throw new IllegalArgumentException("Categoría obligatoria");
        }
        
        Category category = categoryRepository.findById(product.getCategory().getId())
                .orElseThrow(() -> new IllegalArgumentException("La categoría no existe"));
        
        product.setCategory(category);
    }
}
