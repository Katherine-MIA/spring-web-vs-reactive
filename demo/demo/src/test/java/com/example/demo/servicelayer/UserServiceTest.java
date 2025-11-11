package com.example.demo.servicelayer;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import com.example.demo.user.repository.UserRepository;
import com.example.demo.user.service.UserMapper;
import com.example.demo.user.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doCallRealMethod;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @InjectMocks
    private UserService userService;
    @Mock
    private UserRepository userRepository;
    @Spy
    private UserMapper userMapper = Mappers.getMapper(UserMapper.class);
    @Captor
    private ArgumentCaptor<User> userEntityArgumentCaptor;

    @BeforeEach
    public void setup() {
    }

    @Test
    void addUserWithValidFields() {
        CreateUserDTO userDTO = CreateUserDTO.builder().name("name1").email("wtvr@smt.com").build();
        when(userMapper.createUserFromDTO(userDTO)).thenCallRealMethod();
        userService.create(userDTO);
        verify(userRepository).save(userEntityArgumentCaptor.capture());
        User user = userEntityArgumentCaptor.getValue();
        assertEquals(userDTO.getName(), user.getName());
        assertEquals(userDTO.getEmail(), user.getEmail());
    }

    @Test
    void updateUserWithValidFields() {
        User user = new User();
        user.setName("Test");
        user.setEmail("test@gmail.com");
        Optional<User> optionalUser = Optional.of(user);
        UserDTO userDTO = UserDTO.builder()
                .name("Testing")
                .email("test@gmail.ro")
                .build();
        when(userRepository.findById(nullable(Long.class))).thenReturn(optionalUser);
        doCallRealMethod().when(userMapper).updateUserFromDTO(userDTO, user);
        userService.update(userDTO, 1L);
        verify(userRepository).save(userEntityArgumentCaptor.capture());
        User userResult = userEntityArgumentCaptor.getValue();
        assertEquals(userDTO.getName(), userResult.getName());
        assertEquals(userDTO.getEmail(), userResult.getEmail());
    }

    @Test
    void updateUserWithNullFields() {
        User user = new User();
        user.setName("Test");
        user.setEmail("test@mail.com");
        Optional<User> optionalUser = Optional.of(user);
        when(userRepository.findById(anyLong())).thenReturn(optionalUser);
        UserDTO userDTO = UserDTO.builder().build();
        userService.update(userDTO, 1L);
        verify(userRepository).save(userEntityArgumentCaptor.capture());
        User userResult = userEntityArgumentCaptor.getValue();
        assertEquals(user.getName(), userResult.getName());
        assertEquals(user.getEmail(), userResult.getEmail());
    }

    @Test
    void deleteNonexistentUser() throws EntityNotFoundException{
        assertThrows(EntityNotFoundException.class, () -> userService.delete(null));
        verify(userRepository,never()).delete(null);
    }

    @Test
    void findUserByNullId() {
        assertThrows(EntityNotFoundException.class, () -> userService.findOne(null));
    }

}
