package com.examly.springapp.service;

import com.examly.springapp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private List<Product> products = new ArrayList<>();
    private int idCounter = 1;

    @Override
    public Product addProduct(Product product) {
        product.setProductId(idCounter++);
        products.add(product);
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
public Product getProductById(int id) {

    for (Product product : products) {
        if (product.getProductId() == id) {
            return product;
        }
    }
    return null;
}


    @Override
    public Product updateProduct(int id, Product updatedProduct) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                product.setProductName(updatedProduct.getProductName());
                product.setDescription(updatedProduct.getDescription());
                product.setPrice(updatedProduct.getPrice());
                product.setStockQuantity(updatedProduct.getStockQuantity());
                return product;
            }
        }
        return null;
    }
}
