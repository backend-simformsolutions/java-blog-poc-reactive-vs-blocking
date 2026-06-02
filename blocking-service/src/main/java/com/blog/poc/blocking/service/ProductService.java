package com.blog.poc.blocking.service;

import com.blog.poc.blocking.dto.DashboardResponse;
import com.blog.poc.blocking.entity.Product;
import com.blog.poc.blocking.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate;

    public ProductService(ProductRepository productRepository, RestTemplate restTemplate) {
        this.productRepository = productRepository;
        this.restTemplate = restTemplate;
    }

    public DashboardResponse getDashboard() {
        List<Product> products = productRepository.findAll();
        List<Map<String, Object>> productList = products.stream()
                .map(p -> Map.<String, Object>of("id", p.getId(), "name", p.getName(), "category", p.getCategory()))
                .toList();

        @SuppressWarnings("unchecked")
        Map<String, Object> inventory = restTemplate.getForObject(
                "http://localhost:9090/mock/inventory", Map.class);

        @SuppressWarnings("unchecked")
        Map<String, Object> pricing = restTemplate.getForObject(
                "http://localhost:9090/mock/pricing", Map.class);

        return new DashboardResponse(productList, inventory, pricing);
    }
}

