package com.example.demo.user.service;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import com.example.demo.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceMain {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public void create(CreateUserDTO userDTO) {
        checkValidStringInput(userDTO.getName(), userDTO.getEmail());
        User user = userMapper.createUserFromDTO(userDTO);
        userRepository.save(user);
    }

    private void checkValidStringInput(String name, String email){
        if(Objects.nonNull(name) && (name.isEmpty() || name.trim().isEmpty())){
            throw new IllegalArgumentException("name");
        }
        if(Objects.nonNull(email) && (email.isEmpty() || email.trim().isEmpty())){
            throw new IllegalArgumentException("email");
        }
    }

    public void update(UserDTO userDTO, Long id) {
        checkValidStringInput(userDTO.getName(),userDTO.getEmail());
        User user = findOne(id);
        userMapper.updateUserFromDTO(userDTO, user);
        userRepository.save(user);
    }

    public void delete(Long id) {
        User user = findOne(id);
        userRepository.delete(user);
    }

    public User findOne(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User doesn't exist."));
    }
}
