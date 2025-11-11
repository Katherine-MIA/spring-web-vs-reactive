package com.example.demo.product.model.characteristics;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class PhoneCharacteristics extends Characteristics {
    public static final String DISCRIMINATOR = "phone";
    private String color;
    private String brand;
    private String model;
    private String memory;

    @Override
    public String getType(){ return DISCRIMINATOR;}
}
