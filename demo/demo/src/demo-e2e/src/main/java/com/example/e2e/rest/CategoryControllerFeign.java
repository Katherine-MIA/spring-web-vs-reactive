package com.example.e2e.rest;

import com.example.demo.product.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@PropertySource("classpath:application-local.yaml")
@FeignClient(name = "category", url = "localhost:8080")
public interface CategoryControllerFeign {
    @GetMapping("/api/category")
    List<Product> getProductsByCategory(@RequestParam(name = "ln", required = false) String language);
}
