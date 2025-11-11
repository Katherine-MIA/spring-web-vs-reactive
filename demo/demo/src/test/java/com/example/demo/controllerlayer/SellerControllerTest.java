package com.example.demo.controllerlayer;

import com.example.demo.seller.controller.CreateSellerDTO;
import com.example.demo.seller.controller.SellerController;
import com.example.demo.seller.controller.SellerDTO;
import com.example.demo.seller.model.Seller;
import com.example.demo.seller.service.SellerServiceMain;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SellerController.class)
class SellerControllerTest {
    private static final String NAME = "Test Seller";
    private static final String EMAIL = "testseller@mail.com";
    private static final String LOCATION = "Test Location";
    private static final String URI = "/seller/";
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private SellerServiceMain service;

    @Test
    void createValidSeller() throws Exception {
        CreateSellerDTO sellerDTO = CreateSellerDTO.builder()
                .name(NAME)
                .email(EMAIL)
                .location(LOCATION)
                .build();
        mockMvc.perform(post(URI)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(sellerDTO)))
                .andExpect(status().isCreated());
    }

    @Test
    void updateSellerCredentials() throws Exception {
        SellerDTO sellerDTO = SellerDTO.builder()
                .name(NAME)
                .email(EMAIL)
                .location(LOCATION)
                .build();
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonConverter.asJsonString(sellerDTO)))
                .andExpect(status().isAccepted());
    }

    @Test
    void updateSellerNullRequestBody() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.put(URI + "{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().is4xxClientError());
    }

    @Test
    void deleteSeller() throws Exception {
        mockMvc.perform(delete(URI + "{id}", 1))
                .andExpect(status().isAccepted())
                .andReturn();
        verify(service, times(1)).delete(1L);
    }

    @Test
    void getUserForExistingId() throws Exception {
        Seller seller = new Seller();
        seller.setName(NAME);
        when(service.findOne(anyLong())).thenReturn(seller);
        this.mockMvc.perform(get(URI + "1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(NAME));
    }

    @Test
    void getNonExitingUser() throws Exception {
        String errorMessage = "Seller doesn't exist.";
        when(service.findOne(anyLong())).thenThrow(new EntityNotFoundException(errorMessage));
        this.mockMvc.perform(get(URI + "0"))
                .andDo(print())
                .andExpect(status().is4xxClientError())
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.message").value(errorMessage));
    }
}
