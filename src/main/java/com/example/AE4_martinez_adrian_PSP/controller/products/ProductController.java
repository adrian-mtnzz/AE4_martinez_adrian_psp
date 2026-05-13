package com.example.AE4_martinez_adrian_PSP.controller.products;

import com.example.AE4_martinez_adrian_PSP.model.products.Product;
import com.example.AE4_martinez_adrian_PSP.service.products.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    // Obtener todos los productos
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(productService.findAll());
    }
    
    // Obtener un producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return productService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Crear un producto
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        return ResponseEntity.ok(productService.save(product));
    }
    
    // Actualizar un producto
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(productService.update(id, product));
    }
    
    // Eliminar un producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    
    // Obtener un producto por Categoría
    @GetMapping("/category/{name}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String name) {
        return ResponseEntity.ok(productService.findByCategoryName(name));
    }
    
    // Obtener un producto por descuento superior a x
    @GetMapping("/discount/{min}")
    public ResponseEntity<List<Product>> getByDiscount(@PathVariable Integer min) {
        return ResponseEntity.ok(productService.findByDiscountGreaterThan(min));
    }
    
    // Obtener un producto por Stock inferior a x
    @GetMapping("/stock/{max}")
    public ResponseEntity<List<Product>> getByStock(@PathVariable Integer max) {
        return ResponseEntity.ok(productService.findByStockLessThan(max));
    }
    
    // Obtener un producto por nombre
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.findByNameContaining(name));
    }
}
