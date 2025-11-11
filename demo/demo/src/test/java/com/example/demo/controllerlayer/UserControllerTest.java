package com.example.demo.controllerlayer;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.controller.UserController;
import com.example.demo.user.controller.UserDTO;
import com.example.demo.user.model.User;
import com.example.demo.user.service.UserServiceMain;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {
    private static final String USERNAME = "Test User";
    private static final String EMAIL = "testuser@mail.com";
    private static final String URI = "/user/";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private UserServiceMain userService;

    @Test()
    void createValidUser() throws Exception {
        CreateUserDTO userDTO = CreateUserDTO.builder()
                .name(USERNAME)
                .email(EMAIL)
                .build();
        mockMvc.perform(MockMvcRequestBuilders.post(URI)
                        .content(JsonConverter.asJsonString(userDTO))
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    void updateNameAndEmailForUser() throws Exception {
        UserDTO userDTO = UserDTO.builder()
                .name(USERNAME)
                .email(EMAIL)
                .build();
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(userDTO)))
                .andExpect(status().isAccepted());
    }

    @Test
    void updateUserNullRequestBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void deleteUser() throws Exception {
        mockMvc.perform(delete(URI + "{id}", 1))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(userService, times(1)).delete(1L);
    }

    @Test
    void getUserForExistingId() throws Exception {
        User user = new User();
        user.setName(USERNAME);
        when(userService.findOne(anyLong())).thenReturn(user);
        this.mockMvc.perform(get(URI + "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(USERNAME));
    }

    @Test
    void getNonExitingUser() throws Exception {
        String errorMessage = "User doesn't exist.";
        when(userService.findOne(anyLong())).thenThrow(new EntityNotFoundException(errorMessage));
        this.mockMvc.perform(get(URI + "0"))
                .andDo(print())
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value(errorMessage));
    }
}
