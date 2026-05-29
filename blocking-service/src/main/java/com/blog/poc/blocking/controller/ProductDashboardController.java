package com.blog.poc.blocking.controller;

import com.blog.poc.blocking.dto.DashboardResponse;
import com.blog.poc.blocking.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductDashboardController {

    private final ProductService productService;

    public ProductDashboardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/dashboard")
    public DashboardResponse getDashboard() {
        return productService.getDashboard();
    }
}

