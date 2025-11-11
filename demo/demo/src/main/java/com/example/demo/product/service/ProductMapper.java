package com.example.demo.product.service;

import com.example.demo.product.controller.CreateProductDTO;
import com.example.demo.product.controller.ProductDTO;
import com.example.demo.product.model.Product;
import org.mapstruct.BeanMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface ProductMapper {
    @Mapping(target = "description", source = "description")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "numberOfProducts", source = "numberOfProducts")
    @Mapping(target = "characteristics", source = "characteristics")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProductFromDTO(ProductDTO productDTO, @MappingTarget Product product);

    @Mapping(target = "description", source = "description")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "numberOfProducts", source = "numberOfProducts")
    @Mapping(target = "characteristics", source = "characteristics")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Product createProductFromDTO(CreateProductDTO createProductDTO);
}
