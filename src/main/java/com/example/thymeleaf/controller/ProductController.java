package com.example.thymeleaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.thymeleaf.dto.Product;
import com.example.thymeleaf.service.ProductService;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class ProductController {

    @Autowired
    ProductService productService;

    @Autowired
    ModelAndView modelAndView;

    // FETCH ALL PRODUCTS

    @GetMapping("/fall")
    public ModelAndView fetchAllProducts() {

        List<Product> products = productService.fetchAll();

        modelAndView.addObject("products", products);

        modelAndView.setViewName("fetch.html");

        return modelAndView;
    }

    // SAVE PRODUCT FROM FRONTEND FORM

    @PostMapping("/saveproduct")
    public ModelAndView saveProduct(Product product) {

        productService.insertProduct(product);

        ModelAndView mv = new ModelAndView();

        mv.setViewName("redirect:/fall");

        return mv;
    }
    @GetMapping("/edit/{id}")
    public ModelAndView editProduct(@PathVariable int id) {

        Product product = productService.fetchById(id);

        ModelAndView mv = new ModelAndView();

        mv.addObject("product", product);

        mv.setViewName("edit.html");

        return mv;
    }

    @PostMapping("/updateproduct")
    public ModelAndView updateProduct(Product product) {

        productService.insertProduct(product);

        ModelAndView mv = new ModelAndView();

        mv.setViewName("redirect:/fall");

        return mv;
    }
}