package com.blog.poc.reactive.controller;

import com.blog.poc.reactive.dto.DashboardResponse;
import com.blog.poc.reactive.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class ProductDashboardController {

    private final ProductService productService;

    public ProductDashboardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/dashboard")
    public Mono<DashboardResponse> getDashboard() {
        return productService.getDashboard();
    }
}

