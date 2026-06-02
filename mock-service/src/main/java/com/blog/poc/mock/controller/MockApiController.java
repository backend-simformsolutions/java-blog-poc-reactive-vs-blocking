package com.blog.poc.mock.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/mock")
public class MockApiController {

    @GetMapping("/inventory")
    public Map<String, Object> getInventory() throws InterruptedException {
        Thread.sleep(300);
        return Map.of(
                "warehouse", "US-EAST-1",
                "totalStock", 4500,
                "lowStockItems", 12
        );
    }

    @GetMapping("/pricing")
    public Map<String, Object> getPricing() throws InterruptedException {
        Thread.sleep(300);
        return Map.of(
                "currency", "USD",
                "avgPrice", 29.99,
                "discountActive", true
        );
    }
}

