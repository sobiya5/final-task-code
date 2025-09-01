package com.sutherland.demo.controller;

import com.sutherland.demo.model.FinalCodingTest;
import com.sutherland.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/getAllProducts")
    public List<FinalCodingTest> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/getByTypeAndPrice")
    public List<FinalCodingTest> getByTypeAndPrice(@RequestParam String type, @RequestParam double price) {
        return productService.getByTypeAndPrice(type, price);
    }
}