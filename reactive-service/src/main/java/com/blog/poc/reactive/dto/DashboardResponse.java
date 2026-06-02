package com.blog.poc.reactive.dto;

import java.util.List;
import java.util.Map;

public record DashboardResponse(
        List<Map<String, Object>> products,
        Map<String, Object> inventory,
        Map<String, Object> pricing
) {}

