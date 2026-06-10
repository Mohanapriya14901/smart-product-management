package com.example.thymeleaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.thymeleaf.dto.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
