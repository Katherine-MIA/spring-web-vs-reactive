package com.example.demo.product.service;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;

public interface ProductServiceMain {
    void create(CreateProductDTO productDTO);
    void update(ProductDTO productDTO, Long id);
    void delete(Long id);
    public Product findOne(Long id);
}
