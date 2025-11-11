package com.example.demo.seller.service;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import org.mapstruct.BeanMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface SellerMapper {
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "location", source = "location")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateSellerFromDTO(SellerDTO sellerDTO, @MappingTarget Seller seller);

    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "location", source = "location")
    Seller createSellerFromDTO(CreateSellerDTO sellerDTO);
}
