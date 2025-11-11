package com.example.e2e.rest;

import com.example.demo.productprice.controller.CreateProductPriceDTO;
import com.example.demo.productprice.controller.ProductPriceDTO;
import com.example.demo.productprice.model.ProductPrice;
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
@FeignClient(name = "product-price", url = "localhost:8080")
public interface ProductPriceControllerFeign {
    @GetMapping("/product-price/{id}")
    ResponseEntity<ProductPrice> getProductPrice(@PathVariable("id") Long id);

    @DeleteMapping("/product-price/{id}")
    ResponseEntity<String> deleteProductPrice(@PathVariable("id") Long id);

    @PostMapping("/product-price/")
    ResponseEntity<String> createProductPrice(@RequestBody CreateProductPriceDTO productPriceDTO);

    @PutMapping("/product-price/{id}")
    ResponseEntity<String> updateProductPrice(@RequestBody ProductPriceDTO productPriceDTO, @PathVariable("id") Long id);
}
