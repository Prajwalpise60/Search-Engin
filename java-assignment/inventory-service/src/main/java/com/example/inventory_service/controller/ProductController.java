package com.example.inventory_service.controller;

import com.example.inventory_service.entity.Product;
import com.example.inventory_service.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ✅ GET ALL
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // ✅ ADD / SAVE
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.saveProduct(product);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }

    // ✅ SEARCH BY PRICE CONDITION
    // example: /api/products/search?type=greater&price=50
    @GetMapping("/search")
    public List<Product> searchByPrice(
            @RequestParam String type,
            @RequestParam double price) {

        return switch (type.toLowerCase()) {
            case "greater" -> service.priceGreaterThan(price);
            case "less" -> service.priceLessThan(price);
            case "equal" -> service.priceEqual(price);
            default -> throw new RuntimeException("Invalid search type");
        };
    }
}
