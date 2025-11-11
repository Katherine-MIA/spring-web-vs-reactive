package com.example.e2e.rest;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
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
@FeignClient(name = "product", url = "localhost:8080")
public interface ProductControllerFeign {
    @GetMapping("/product/{id}")
    ResponseEntity<Product> getProduct(@PathVariable("id") Long id);

    @DeleteMapping("/product/{id}")
    ResponseEntity<String> deleteProduct(@PathVariable("id") Long id);

    @PostMapping("/product/")
    ResponseEntity<String> createProduct(@RequestBody CreateProductDTO productDTO);

    @PutMapping("/product/{id}")
    ResponseEntity<String> updateProduct(@RequestBody ProductDTO productDTO, @PathVariable("id") Long id);
}
