package com.example.demo.seller.controller;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Builder
@Setter
@Getter
public class CreateSellerDTO {
    @NonNull
    String name;
    @NonNull
    String email;
    @NonNull
    String location;
}
