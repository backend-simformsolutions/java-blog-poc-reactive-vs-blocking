package com.blog.poc.reactive.service;

import com.blog.poc.reactive.dto.DashboardResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {

    private final WebClient webClient;

    private static final List<Map<String, Object>> PRODUCTS = List.of(
            Map.of("id", 1, "name", "Wireless Mouse", "category", "Electronics"),
            Map.of("id", 2, "name", "Mechanical Keyboard", "category", "Electronics"),
            Map.of("id", 3, "name", "Standing Desk", "category", "Furniture"),
            Map.of("id", 4, "name", "Monitor Arm", "category", "Accessories"),
            Map.of("id", 5, "name", "USB-C Hub", "category", "Electronics")
    );

    public ProductService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<DashboardResponse> getDashboard() {
        Mono<List<Map<String, Object>>> productsMono = Mono.just(PRODUCTS);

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

