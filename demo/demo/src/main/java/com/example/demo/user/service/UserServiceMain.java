package com.example.demo.user.service;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;

public interface UserServiceMain {
    void create(CreateUserDTO userDTO);
    void update(UserDTO userDTO, Long id);
    void delete(Long id);
    User findOne(Long id);
}
