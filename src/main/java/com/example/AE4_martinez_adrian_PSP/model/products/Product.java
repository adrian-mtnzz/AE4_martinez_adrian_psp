package com.example.AE4_martinez_adrian_PSP.model.products;

import com.example.AE4_martinez_adrian_PSP.model.categories.Category;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;
    
    @Column(name="name", nullable = false)
    private String name;
    
    @Column(name="description")
    private String description;
    
    @Column(name="base_price", nullable = false)
    private Double basePrice;
    
    @Column(name="discount")
    private Integer discount;
    
    @Column(name="stock", nullable = false)
    private Integer stock;
    
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    public Double getFinalPrice() {
        if (discount == null || discount <= 0) {
            return basePrice;
        }
        return basePrice - (basePrice * discount / 100.0);
    }
}
