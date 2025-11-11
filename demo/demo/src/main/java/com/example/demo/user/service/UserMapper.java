package com.example.demo.user.service;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface UserMapper {
    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDTO(UserDTO userDTO, @MappingTarget User user);

    @Mapping(target = "name", source = "name")
    @Mapping(target = "email", source = "email")
    User createUserFromDTO(CreateUserDTO userDTO);
}
