package com.example.demo.product.model.characteristics;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClothingItemCharacteristics extends Characteristics {
    public static final String DISCRIMINATOR = "clothing_item";
    private String color;
    private String brand;
    private String size;

    @Override
    public String getType(){ return DISCRIMINATOR;}
}
