package com.example.e2e.rest;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@PropertySource("classpath:application-local.yaml")
@FeignClient(name = "seller", url = "localhost:8080")
public interface SellerControllerFeign {
    @GetMapping("/seller/{id}")
    ResponseEntity<Seller> getSeller(@PathVariable("id") Long id);

    @DeleteMapping("/seller/{id}")
    ResponseEntity<String> deleteSeller(@PathVariable("id") Long id);

    @PostMapping("/seller/")
    ResponseEntity<String> createSeller(@RequestBody CreateSellerDTO sellerDTO);

    @PutMapping("/seller/{id}")
    ResponseEntity<String> updateSeller(@RequestBody SellerDTO sellerDTO, @PathVariable("id") Long id);
}
