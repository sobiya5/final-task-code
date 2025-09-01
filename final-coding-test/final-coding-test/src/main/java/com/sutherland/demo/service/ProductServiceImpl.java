package com.sutherland.demo.service;

import com.sutherland.demo.model.FinalCodingTest;
import com.sutherland.demo.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private List<FinalCodingTest> products = Arrays.asList(
            new FinalCodingTest(101, "RedTape", "Shoes", 1500),
            new FinalCodingTest(102, "AllenSolley", "Shirts", 1000),
            new FinalCodingTest(103, "WoodLand", "Shoes", 2500),
            new FinalCodingTest(104, "Oxemberg", "Shirts", 900),
            new FinalCodingTest(105, "Arrow", "Shirts", 1100),
            new FinalCodingTest(106, "Bata", "Shoes", 899),
            new FinalCodingTest(107, "Raymond", "Blazers", 3000),
            new FinalCodingTest(108, "ParkAvenue", "Blazers", 2500),
            new FinalCodingTest(109, "PeterEngland", "Shirts", 1200),
            new FinalCodingTest(110, "LondonBridge", "Shirts", 700)
    );

    @Override
    public List<FinalCodingTest> getAllProducts() {
        return products;
    }

    @Override
    public List<FinalCodingTest> getByTypeAndPrice(String type, double price) {
        return products.stream()
                .filter(product -> product.getProductType().equalsIgnoreCase(type) && product.getPrice() > price)
                .collect(Collectors.toList());
    }
}