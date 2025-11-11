package com.example.demo.productprice.controller;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CreateProductPriceDTO {
    @NonNull
    private Long productId;
    @NonNull
    private Long sellerId;
    @NonNull
    private Double price;
}
