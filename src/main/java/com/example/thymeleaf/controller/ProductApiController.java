package com.example.thymeleaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.thymeleaf.dto.Product;
import com.example.thymeleaf.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductApiController {

    @Autowired
    ProductService productService;

    // GET ALL PRODUCTS

    @GetMapping("/products")
    public List<Product> fetchAllProducts() {

        return productService.fetchAll();
    }

    // GET PRODUCT BY ID

    @GetMapping("/product/{id}")
    public Product fetchProductById(@PathVariable int id) {

        return productService.fetchById(id);
    }

    // INSERT PRODUCT

    @PostMapping("/product")
    public String insertProduct(@RequestBody Product product) {

        productService.insertProduct(product);

        return "Product Added Successfully";
    }

    // DELETE PRODUCT

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable int id) {

        productService.deleteProduct(id);

        return "Product Deleted Successfully";
    }
}