package com.assignment.search_service.client;

import com.assignment.search_service.dto.ProductDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class InventoryClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<ProductDto> fetchProducts() {

        String url = "http://localhost:8081/api/products";

        ProductDto[] response =
                restTemplate.getForObject(url, ProductDto[].class);

        return Arrays.asList(response);
    }
}
