package com.blog.poc.reactive.repository;

import com.blog.poc.reactive.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

