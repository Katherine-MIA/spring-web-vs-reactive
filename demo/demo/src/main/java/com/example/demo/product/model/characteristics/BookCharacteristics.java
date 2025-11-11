package com.example.demo.product.model.characteristics;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BookCharacteristics extends Characteristics {
    public static final String DISCRIMINATOR = "book";

    private String author;
    private Integer year;
    private Integer pages;

    @Override
    public String getType(){ return DISCRIMINATOR;}
}
