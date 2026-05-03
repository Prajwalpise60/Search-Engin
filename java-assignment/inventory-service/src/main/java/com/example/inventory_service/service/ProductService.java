package com.example.inventory_service.service;

import com.example.inventory_service.entity.Product;
import com.example.inventory_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public List<Product> priceGreaterThan(double price) {
        return repository.findByPriceGreaterThan(price);
    }

    public List<Product> priceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }

    public List<Product> priceEqual(double price) {
        return repository.findByPrice(price);
    }
}
