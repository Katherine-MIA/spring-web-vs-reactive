package com.example.demo.productprice.service;

import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;

public interface ProductPriceServiceMain {
    void create(CreateProductPriceDTO productPriceDTO);

    void update(ProductPriceDTO productPriceDTO, Long id);

    void delete(Long id);

    ProductPrice findOne(Long id);
}
