package com.assignment.search_service.service;

import com.assignment.search_service.client.InventoryClient;
import com.assignment.search_service.dto.ProductDto;
import com.assignment.search_service.util.PriceFilterType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class SearchService {

    private final InventoryClient client;

    public SearchService(InventoryClient client) {
        this.client = client;
    }

    public List<String> searchProducts(double price, PriceFilterType type) {

        Stream<ProductDto> stream = client.fetchProducts().stream();

        switch (type) {
            case LESS_THAN ->
                    stream = stream.filter(p -> p.getPrice() < price);
            case GREATER_THAN ->
                    stream = stream.filter(p -> p.getPrice() > price);
            case EQUAL ->
                    stream = stream.filter(p -> p.getPrice() == price);
        }

        return stream
                .map(ProductDto::getName)
                .sorted()
                .toList();
    }
}
