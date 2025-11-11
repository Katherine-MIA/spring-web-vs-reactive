package com.example.demo.product.controller;

import com.example.demo.product.model.characteristics.Characteristics;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO implements Serializable {
    private String name;
    private String description;
    private Integer numberOfProducts;
    private Characteristics characteristics;
}
