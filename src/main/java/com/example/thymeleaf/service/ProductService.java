package com.example.thymeleaf.service;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.thymeleaf.dto.Product;
import com.example.thymeleaf.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public String insertProduct(Product product) {
        productRepository.save(product);
        return "data inserted";
    }

    public List<Product> fetchAll() {
        List<Product> p = productRepository.findAll();
        if (p.isEmpty()) {
            return null;
        } else {
            return p;
        }
    }
    public String deleteProduct(int pid) {

        productRepository.deleteById(pid);

        return "Product Deleted Successfully";
    }
    public Product fetchById(int pid) {

        return productRepository.findById(pid).orElse(null);
    }
}
