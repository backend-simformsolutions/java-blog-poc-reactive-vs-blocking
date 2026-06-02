package com.blog.poc.blocking.repository;

import com.blog.poc.blocking.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

