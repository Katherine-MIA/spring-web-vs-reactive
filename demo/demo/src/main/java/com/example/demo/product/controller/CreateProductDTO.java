package com.example.demo.product.controller;

import com.example.demo.product.model.characteristics.Characteristics;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CreateProductDTO {
    @NonNull
    private String name;
    private String description;
    private Integer numberOfProducts;
    private Characteristics characteristics;
}
