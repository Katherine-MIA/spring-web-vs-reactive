package com.example.demo.seller.service;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;

public interface SellerServiceMain {
    void create(CreateSellerDTO sellerDTO);
    void update(SellerDTO sellerDTO, Long sellerId);
    void delete(Long id);
    Seller findOne(Long id);
}
