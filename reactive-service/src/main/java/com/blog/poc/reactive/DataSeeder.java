package com.blog.poc.reactive;

import com.blog.poc.reactive.entity.Product;
import com.blog.poc.reactive.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        productRepository.save(new Product("Wireless Mouse", "Electronics"));
        productRepository.save(new Product("Mechanical Keyboard", "Electronics"));
        productRepository.save(new Product("Standing Desk", "Furniture"));
        productRepository.save(new Product("Monitor Arm", "Accessories"));
        productRepository.save(new Product("USB-C Hub", "Electronics"));
    }
}

