package com.example.demo.category.service;

import com.example.demo.product.model.Product;

import java.util.List;

public interface CategoryServiceMain {
    List<Product> getProductsByCategory(String language);
}
