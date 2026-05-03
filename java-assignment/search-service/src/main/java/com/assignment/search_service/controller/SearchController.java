package com.assignment.search_service.controller;

import com.assignment.search_service.service.SearchService;
import com.assignment.search_service.util.PriceFilterType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SearchController {

    private final SearchService service;

    public SearchController(SearchService service) {
        this.service = service;
    }

    @GetMapping("/search")
    public List<String> search(
            @RequestParam double price,
            @RequestParam PriceFilterType type
    ) {
        return service.searchProducts(price, type);
    }
}
