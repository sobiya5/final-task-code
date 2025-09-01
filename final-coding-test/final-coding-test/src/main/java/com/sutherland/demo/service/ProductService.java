package com.sutherland.demo.service;

import com.sutherland.demo.model.FinalCodingTest;
import java.util.List;

public interface ProductService {

    List<FinalCodingTest> getAllProducts();

    List<FinalCodingTest> getByTypeAndPrice(String type, double price);
}