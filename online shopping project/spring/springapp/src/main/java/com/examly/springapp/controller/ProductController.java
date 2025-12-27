package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();
    private int idCounter = 1;

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        product.setProductId(idCounter++);
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    
    @GetMapping("/{id}")
public ResponseEntity<Product> getProductById(@PathVariable int id) {

    for (Product product : products) {
        if (product.getProductId() == id) {
            return ResponseEntity.ok(product); 
        }
    }
    return ResponseEntity.notFound().build(); 
}


    
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestBody Product updatedProduct) {

        for (Product product : products) {
            if (product.getProductId() == id) {
                product.setProductName(updatedProduct.getProductName());
                product.setDescription(updatedProduct.getDescription());
                product.setPrice(updatedProduct.getPrice());
                product.setStockQuantity(updatedProduct.getStockQuantity());
                return ResponseEntity.ok(product);
            }
        }
        return ResponseEntity.notFound().build();
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable int id) {  
        return ResponseEntity.noContent().build();
    }
}
