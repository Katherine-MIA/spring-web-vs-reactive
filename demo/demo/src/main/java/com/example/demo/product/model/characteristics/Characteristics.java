package com.example.demo.product.model.characteristics;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.io.Serializable;

@JsonTypeInfo(use =  JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
    @JsonSubTypes({
            @JsonSubTypes.Type(value = BookCharacteristics.class, name = "book"),
            @JsonSubTypes.Type(value = PhoneCharacteristics.class, name = "phone"),
            @JsonSubTypes.Type(value = ClothingItemCharacteristics.class, name = "clothing_item")
    })
public abstract class Characteristics implements Serializable {
    @JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
    public abstract String getType();
}
