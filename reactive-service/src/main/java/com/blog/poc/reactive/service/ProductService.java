package com.blog.poc.reactive.service;

import com.blog.poc.reactive.dto.DashboardResponse;
import com.blog.poc.reactive.entity.Product;
import com.blog.poc.reactive.repository.ProductRepository;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final WebClient webClient;

    public ProductService(ProductRepository productRepository, WebClient webClient) {
        this.productRepository = productRepository;
        this.webClient = webClient;
    }

    public Mono<DashboardResponse> getDashboard() {
        List<Product> products = productRepository.findAll();
        List<Map<String, Object>> productList = products.stream()
                .map(p -> Map.<String, Object>of("id", p.getId(), "name", p.getName(), "category", p.getCategory()))
                .toList();

        Mono<List<Map<String, Object>>> productsMono = Mono.just(productList);

        Mono<Map<String, Object>> inventoryMono = webClient.get()
                .uri("/mock/inventory")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<>() {});

        Mono<Map<String, Object>> pricingMono = webClient.get()
                .uri("/mock/pricing")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<>() {});

        return Mono.zip(productsMono, inventoryMono, pricingMono)
                .map(tuple -> new DashboardResponse(
                        tuple.getT1(),
                        tuple.getT2(),
                        tuple.getT3()
                ));
    }
}

