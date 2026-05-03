package com.example.inventory_service.controller;

import com.example.inventory_service.entity.Product;
import com.example.inventory_service.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class InventoryController {

    private final ProductRepository productRepository;

    public InventoryController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/inventory/products")
    public List<Product> getProducts() {

        // Dummy data (for assignment)
        productRepository.save(new Product("Pen", 10));
        productRepository.save(new Product("Notebook", 45));
        productRepository.save(new Product("Bag", 120));

        return productRepository.findAll();
    }
}
